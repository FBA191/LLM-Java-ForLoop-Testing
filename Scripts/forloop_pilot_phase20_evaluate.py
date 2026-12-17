#!/usr/bin/env python3
"""Phase 20: execute reviewed, unchanged generated tests only in Bubblewrap.

The previously validated Phase 17 sandbox executor is loaded byte-for-byte
from its archived runner. This stage never invokes a model or repairs a test.
"""
import argparse
import collections
import csv
from datetime import datetime
import hashlib
import importlib.util
import io
import json
import os
from pathlib import Path, PurePosixPath
import shutil
import sys
import zipfile

HOME=Path.home()
ROOT=HOME/'forloop_experiment_phase20'
SCREEN=HOME/'forloop_pilot_phase19_screen'
GEN=ROOT/'generate_20261216_103701_059556.zip'
GEN_SHA='49fafe7d0709df4eac72af2d05ea8c42b453c4572239a48dd505e2e6e2e5e61f'
REVIEW_SHA='7d6d1f8ac053a67eca2d9199c75771ae20828a0d2cda9c8e967f8f9f4d642ef4'
OLD_EVAL=HOME/'forloop_pilot_phase17/isolated_evaluate_20261215_174439_516582.zip'
OLD_RUNNER_SHA='7db9d103444eafd51bea302e07bb6b7fe6b001766dc457d635000811c9c84186'
D4J=HOME/'defects4j-v3.0.0'
APPROVED='APPROVED_FOR_ISOLATED_EVALUATION'
FIELDS=['trial','case','stratum','model','variant','repeat','seed','generation_status','review_disposition','source_sha256',
        'fixed_status','buggy_status','fixed_compiled','buggy_compiled','fixed_tests','buggy_tests',
        'fixed_failures','buggy_failures','fixed_errors','buggy_errors','classification']


def require(ok,msg):
    if not ok: raise RuntimeError(msg)


def sha(data): return hashlib.sha256(data).hexdigest()


def dump(path,data): path.write_text(json.dumps(data,indent=2,ensure_ascii=False)+'\n',encoding='utf-8')


def read_csv(data): return list(csv.DictReader(io.StringIO(data.decode('utf-8-sig'))))


def csvout(path,rows,fields):
    with path.open('w',encoding='utf-8-sig',newline='') as f:
        w=csv.DictWriter(f,fieldnames=fields); w.writeheader(); w.writerows(rows)


def check_zip(z):
    names=[i.filename for i in z.infolist() if not i.is_dir()]
    require(len(set(names))==len(names),'Duplicate archive paths')
    manifest={}
    for line in z.read('SHA256SUMS.txt').decode('utf-8-sig').splitlines():
        if not line: continue
        h,n=line.split('  ',1); p=PurePosixPath(n)
        require(not p.is_absolute() and '..' not in p.parts and '\\' not in n and n not in manifest,'Unsafe manifest path')
        manifest[n]=h
    require(set(manifest)==set(names)-{'SHA256SUMS.txt'},'Archive manifest mismatch')
    for n,h in manifest.items(): require(sha(z.read(n))==h,'Archive checksum mismatch: '+n)


def check_inputs(review_path):
    require(GEN.is_file() and review_path.is_file(),'Missing generation archive or review manifest')
    require(sha(GEN.read_bytes())==GEN_SHA,'Generation archive SHA256 differs from reviewed artifact')
    review_bytes=review_path.read_bytes(); require(sha(review_bytes)==REVIEW_SHA,'Review manifest SHA256 differs')
    review=json.loads(review_bytes)
    require(review['generation_archive']==GEN.name and review['generation_archive_sha256']==GEN_SHA,'Wrong review archive')
    require(len(review['trials'])==144 and review['counts']=={APPROVED:121,'PRESERVE_FORMAT_FAILURE':22,'EXCLUDE_REFLECTION':1},'Unexpected review counts')
    reviewed={r['trial']:r for r in review['trials']}; require(len(reviewed)==144,'Duplicate review rows')
    sources={}
    with zipfile.ZipFile(GEN) as z:
        check_zip(z); protocol=json.loads(z.read('protocol.json')); plan=json.loads(z.read('trial_plan.json')); environment=json.loads(z.read('environment.json'))
        generation=z.read('generation.csv'); rows=read_csv(generation)
        require(sha(generation)==review['generation_csv_sha256'] and sha(z.read('protocol.json'))==review['frozen_protocol_sha256'],'Frozen generation metadata differs')
        require(protocol['planned_requests']==144 and len(plan)==len(rows)==144 and len(protocol['cases'])==8,'Unexpected protocol size')
        require(protocol['primary']==['Closure-131','Closure-65','Lang-42','Math-79'] and protocol['supplementary']==['Closure-120','Compress-23','JacksonDatabind-93','Math-33'],'Unexpected frozen strata')
        require(environment['models']==protocol['models'] and environment['options']==protocol['options'],'Frozen model/options mismatch')
        require(sha(z.read('runner.py'))==environment['runner_sha256'],'Generation runner checksum mismatch')
        require([r['trial'] for r in rows]==[f'R{i:03d}' for i in range(1,145)],'Trial IDs mismatch')
        require(len({(r['case'],r['model'],r['variant'],r['seed']) for r in rows})==144,'Duplicated trial combination')
        for r,p in zip(rows,plan):
            t=r['trial']; rev=reviewed[t]
            require(all(str(r[k])==str(p[k])==str(rev[k]) for k in ['trial','case','stratum','model','variant','repeat','seed']),'Trial metadata differs: '+t)
            require(rev['status']==r['status'] and rev['source_sha256']==r['source_sha256'],'Review row differs: '+t)
            prompt=z.read(t+'/prompt.txt'); name=r['case']+'__'+r['variant']+'.txt'
            require(sha(prompt)==protocol['prompt_hashes'][name],'Prompt checksum mismatch: '+t)
            req=json.loads(z.read(t+'/request.json'))
            require(req['model']==r['model'] and req['prompt'].encode('utf-8')==prompt and req['options']==dict(protocol['options'],seed=int(r['seed'])),'Request mismatch: '+t)
            decision=rev['disposition']; src_path=t+'/GeneratedLoopTest.java'
            if r['source_sha256']:
                src=z.read(src_path); require(sha(src)==r['source_sha256'],'Source changed: '+t)
            else: src=None
            if decision==APPROVED:
                require(r['status']=='PENDING_HUMAN_REVIEW' and src is not None and int(r['test_count'])>0,'Unreviewable approval: '+t)
                sources[t]=src
            elif decision=='EXCLUDE_REFLECTION':
                require(t=='R083' and src is not None and b'Class.forName(className)' in src,'Unexpected reflection exclusion')
            else:
                require(decision=='PRESERVE_FORMAT_FAILURE' and r['status']=='PACKAGE_OR_FORMAT_REVIEW','Invalid format exclusion: '+t)
    require(len(sources)==121,'Unexpected approved test count')
    require(OLD_EVAL.is_file(),'Frozen Phase17 isolated evaluator archive missing')
    with zipfile.ZipFile(OLD_EVAL) as z:
        old=z.read('runner.py'); require(sha(old)==OLD_RUNNER_SHA,'Old isolated executor differs from pinned runner')
    # Verify both versions' selected source bytes in the uninstrumented checkout.
    for c,meta in protocol['cases'].items():
        for v,side in [('b','buggy'),('f','fixed')]:
            work=SCREEN/meta['audit_directory']/'checkouts'/c/v
            require(work.is_dir() and work.resolve().is_relative_to(SCREEN.resolve()),'Missing/unsafe audited checkout: '+c)
            require(sha((work/meta['source_rel']).read_bytes())==meta[side+'_source_sha256'],'Audited source changed: '+c+' '+v)
    return protocol,rows,reviewed,sources,review_bytes,old


def load_executor(root,old):
    p=root/'frozen_phase17_isolated_executor.py'; p.write_bytes(old)
    sys.path.insert(0,str(HOME))
    spec=importlib.util.spec_from_file_location('phase17_frozen_executor_phase20',p)
    require(spec is not None and spec.loader is not None,'Cannot import pinned isolated executor')
    m=importlib.util.module_from_spec(spec); spec.loader.exec_module(m)
    return m


def under(path,root):
    return path.is_relative_to(root.resolve())


def classpaths(m,info,root,protocol):
    result={}
    for case,meta in protocol['cases'].items():
        for v in ('b','f'):
            work=(SCREEN/meta['audit_directory']/'checkouts'/case/v).resolve()
            logs=root/'classpath'/case/v; logs.mkdir(parents=True)
            cp=m.base.export(info['d4j'],work,'cp.test',logs)
            bc=m.base.export(info['d4j'],work,'dir.bin.classes',logs)
            bt=m.base.export(info['d4j'],work,'dir.bin.tests',logs)
            st=m.base.export(info['d4j'],work,'dir.src.tests',logs)
            classes=(work/Path(bc)).resolve(); test_bins=(work/Path(bt)).resolve(); test_source=(work/Path(st)).resolve()
            require(classes.is_dir() and under(classes,work) and classes!=work,'Invalid production class directory: '+case)
            focal=classes/(meta['class'].replace('.','/')+'.class')
            require(focal.is_file(),'Focal classfile absent: '+case+' '+v)
            focal_sha=sha(focal.read_bytes())
            if v=='b':require(focal_sha==meta['buggy_classfile_sha256'][meta['class']],'Buggy focal classfile changed: '+case)
            entries=list(dict.fromkeys([str(classes)]+[str((work/Path(x)).resolve()) if not Path(x).is_absolute() else x for x in cp.split(os.pathsep) if x]))
            mounts=[]; missing=[]; excluded=[]; hashes={}; seen=set()
            for entry in entries:
                p=Path(entry); q=p.resolve()
                require(p.is_absolute() and under(q,HOME),'Classpath not under allowed user data root: '+entry)
                if q==work or under(q,test_bins) or under(q,test_source):
                    excluded.append((entry,'checkout root or benchmark test binaries/source')); continue
                rel=q.relative_to(work).parts if under(q,work) else ()
                if rel and ('test' in rel or 'tests' in rel or 'test-classes' in rel or 'test-resources' in rel or 'testsrc' in rel):
                    excluded.append((entry,'test resources or test directory')); continue
                if not p.exists(): missing.append(entry); continue
                allowed=under(q,work) or under(q,D4J/'framework/projects') or under(q,D4J/'framework/lib') or (under(q,HOME/'.m2/repository') and q.is_file() and q.suffix=='.jar')
                require(allowed,'Classpath outside approved dependency trees: '+str(q))
                require(q.is_dir() or (q.is_file() and q.suffix.lower()=='.jar'),'Unexpected classpath type: '+str(q))
                # Never mount the Defects4J repository root or user home. The
                # original dependency-relative layout is retained for JAR manifests.
                dest='/deps/'+q.relative_to(HOME.resolve()).as_posix()
                if dest in seen:continue
                seen.add(dest); mounts.append((str(q),dest))
                if q.is_file(): hashes[str(q)]=sha(q.read_bytes())
            require(mounts and Path(mounts[0][0])==classes,'Missing production classpath')
            dump(logs/'effective.json',{'host_entries':entries,'mounts':mounts,'missing_entries':missing,
                 'excluded_test_entries':excluded,'dependency_jar_sha256':hashes,'focal_classfile_sha256':focal_sha,
                 'classpath_order_preserved':True,'no_checkout_root_or_benchmark_test_classes_mounted':True})
            result[case,v]=mounts
            print('CLASSPATH_OK',case,v,'mounts',len(mounts),'test entries excluded',len(excluded),flush=True)
    return result


def smoke(m,info,root,cp,protocol):
    out=[]; net=os.readlink('/proc/self/ns/net')
    for c,meta in protocol['cases'].items():
        pkg=meta['package']; cls=meta['class'].replace('$','.')
        for v in ('b','f'):
            for mode,expected in [('positive','PASS'),('negative','FAIL')]:
                if mode=='positive':
                    body=('assertNotNull('+cls+'.class); assertFalse(new java.io.File("/mnt/c").exists()); '
                          +'assertFalse(new java.io.File('+json.dumps(str(HOME))+').exists()); '
                          +'assertFalse(java.nio.file.Files.readSymbolicLink(java.nio.file.Paths.get("/proc/self/ns/net")).toString().equals('+json.dumps(net)+'));')
                else: body='assertTrue(false);'
                source=('package '+pkg+';\npublic class Phase20SandboxSmoke extends junit.framework.TestCase { public void testSmoke() throws Exception { '+body+' } }\n').encode()
                r=m.execute(info,cp[c,v],source,pkg,'Phase20SandboxSmoke',root/'reference'/c/v/mode,1)
                ok=r['status']==expected and (mode=='positive' or (r['failures']==1 and r['errors']==0))
                out.append(dict(case=c,version=v,mode=mode,expected=expected,confirmed=ok,**r))
                print('ISOLATION_REFERENCE',c,v,mode,r['status'],'OK' if ok else 'BLOCKED',flush=True)
    csvout(root/'smoke.csv',out,list(out[0])); confirmed=sum(r['confirmed'] for r in out)
    dump(root/'smoke_summary.json',{'confirmed':confirmed,'planned':32})
    print('ISOLATED_REFERENCE_CHECKS:',confirmed,'OF 32',flush=True)
    require(confirmed==32,'Isolation/reference checks incomplete; no generated Java executed')


def evaluate(m,info,root,cp,protocol,rows,reviewed,sources):
    out=[]
    for g in rows:
        t,c=g['trial'],g['case']; row={k:g[k] for k in ('trial','case','stratum','model','variant','repeat','seed','source_sha256')}
        decision=reviewed[t]['disposition']; row.update(generation_status=g['status'],review_disposition=decision)
        if t in sources:
            src=sources[t]; require(sha(src)==g['source_sha256'],'Reviewed source changed: '+t)
            side_results={}
            for v,side in [('f','fixed'),('b','buggy')]:
                logs=root/t/v
                r=m.execute(info,cp[c,v],src,protocol['cases'][c]['package'],'GeneratedLoopTest',logs,int(g['test_count']))
                dump(logs/'result.json',r); side_results[v]=r
                for k in ('status','compiled','tests','failures','errors'):row[side+'_'+k]=r[k]
            row['classification']=m.base.paired(side_results['f']['status'],side_results['b']['status'])
        else:
            row['fixed_status']=row['buggy_status']='NOT_RUN'
            row['classification']='NOT_EVALUATED_REFLECTION' if decision=='EXCLUDE_REFLECTION' else 'NOT_EVALUATED_FORMAT'
        out.append(row); csvout(root/'evaluation.csv',out,FIELDS)
        print(t,c,g['model'],g['variant'],row['fixed_status'],row['buggy_status'],row['classification'],flush=True)
    require(len(out)==144,'Incomplete planned denominator')
    return out


def summarize(rows):
    groups={}
    for r in rows:
        key=' | '.join((r['stratum'],r['model'],r['variant']))
        groups.setdefault(key,[]).append(r)
    return {'planned':len(rows),'review_dispositions':dict(collections.Counter(r['review_disposition'] for r in rows)),
        'fixed_status':dict(collections.Counter(r['fixed_status'] for r in rows)),
        'buggy_status':dict(collections.Counter(r['buggy_status'] for r in rows)),
        'classifications':dict(collections.Counter(r['classification'] for r in rows)),
        'differential_candidates':[r['trial'] for r in rows if r['fixed_status']=='PASS' and r['buggy_status']=='FAIL'],
        'groups':{k:{'planned':len(v),'fixed_compiled':sum(r.get('fixed_compiled') is True for r in v),'fixed_pass':sum(r['fixed_status']=='PASS' for r in v),
                 'differential_candidates':sum(r['fixed_status']=='PASS' and r['buggy_status']=='FAIL' for r in v),
                 'classifications':dict(collections.Counter(r['classification'] for r in v))} for k,v in groups.items()},
        'limitations':'Differential failures are candidates pending causal patch/failure review. No line, branch or loop-iteration coverage measured here. All 144 planned rows retained. No repairs or model inference.'}


def seal(root):
    files=sorted(p for p in root.rglob('*') if p.is_file() and p.name!='SHA256SUMS.txt')
    (root/'SHA256SUMS.txt').write_text(''.join(f'{sha(p.read_bytes())}  {p.relative_to(root).as_posix()}\n' for p in files),encoding='utf-8')
    out=root.with_suffix('.zip')
    with zipfile.ZipFile(out,'w',compression=zipfile.ZIP_DEFLATED) as z:
        for p in sorted(root.rglob('*')):
            if p.is_file(): z.write(p,p.relative_to(root).as_posix())
    downloads=Path('/mnt/c/Users/Admin/Downloads')
    print('LOCAL_ZIP:',out,flush=True)
    if downloads.is_dir():
        dest=downloads/('phase20_'+out.name); shutil.copyfile(out,dest); print('DOWNLOADS_ZIP:',dest,flush=True)


def run(review_path,preflight=False):
    protocol,rows,reviewed,sources,review_bytes,old=check_inputs(review_path)
    print('EVIDENCE_INTEGRITY_OK: 144 planned rows, 121 approved exact sources, 22 preserved format failures, 1 reflection exclusion.',flush=True)
    require(shutil.which('bwrap'),'Bubblewrap not available')
    binary=shutil.which('defects4j'); require(binary and Path(binary).resolve()==(D4J/'framework/bin/defects4j').resolve(),'Select pinned Defects4J v3.0.0 on PATH')
    if preflight:
        print('PREFLIGHT_OK: no generated execution and no model inference.',flush=True); return
    root=ROOT/('isolated_evaluate_'+datetime.now().strftime('%Y%m%d_%H%M%S_%f')); root.mkdir(parents=True)
    shutil.copyfile(Path(__file__),root/'runner.py'); (root/'review_manifest.json').write_bytes(review_bytes)
    dump(root/'protocol.json',protocol); dump(root/'input_integrity.json',{'generation_archive':GEN.name,'generation_sha256':GEN_SHA,'review_sha256':REVIEW_SHA,'frozen_isolation_executor_sha256':OLD_RUNNER_SHA})
    try:
        m=load_executor(root,old); info=m.base.environment(root)
        require(all(info.get(k) for k in ('java11','javac11','pinned_d4j')),'Java or pinned Defects4J environment mismatch')
        info['phase']='20_isolated_evaluation'; info['runner_sha256']=sha(Path(__file__).read_bytes()); dump(root/'environment.json',info)
        cp=classpaths(m,info,root,protocol); smoke(m,info,root,cp,protocol)
        out=evaluate(m,info,root,cp,protocol,rows,reviewed,sources)
        summary=summarize(out); dump(root/'summary.json',summary)
        print('PHASE20_EVALUATION_SUMMARY:',json.dumps(summary,indent=2),flush=True)
        print('EVALUATION_COMPLETE: 144 planned rows; no repairs, no model inference.',flush=True)
    finally: seal(root)


def selftest():
    rows=[dict(stratum='primary',model='m',variant='generic',review_disposition=APPROVED,trial='R001',fixed_status='PASS',buggy_status='FAIL',fixed_compiled=True,classification='DIFFERENTIAL_FAILURE_REVIEW_CAUSE'),
          dict(stratum='primary',model='m',variant='loop_aware',review_disposition='PRESERVE_FORMAT_FAILURE',trial='R002',fixed_status='NOT_RUN',buggy_status='NOT_RUN',classification='NOT_EVALUATED_FORMAT')]
    s=summarize(rows); assert s['planned']==2 and s['differential_candidates']==['R001'] and s['fixed_status']=={'PASS':1,'NOT_RUN':1}
    assert len(FIELDS)==21
    print('SELFTEST_OK: planned-denominator summary and differential-candidate classification. No Java, Bubblewrap or LLM executed.')


if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__); g=p.add_mutually_exclusive_group(required=True)
    g.add_argument('--selftest',action='store_true'); g.add_argument('--preflight',action='store_true'); g.add_argument('--evaluate',action='store_true'); p.add_argument('--review-manifest',type=Path)
    a=p.parse_args()
    if a.selftest:selftest()
    elif not a.review_manifest:p.error('--review-manifest required')
    else:run(a.review_manifest.expanduser().resolve(),a.preflight)
