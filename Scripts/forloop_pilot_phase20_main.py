#!/usr/bin/env python3
"""Freeze and run the Phase 20 held-out test-generation experiment.

Preparation makes no Ollama generation calls. Only original buggy production
source and declarations from its compiled classes enter prompts. Reference
tests, loop probes, fixes, patch text and failure data are never sent.
"""
import argparse
import csv
from datetime import datetime
import hashlib
import json
import os
from pathlib import Path, PurePosixPath
import random
import re
import shutil
import subprocess
import sys
import time
import urllib.request
import zipfile

HOME=Path.home()
SCREEN=HOME/'forloop_pilot_phase19_screen'
ROOT=HOME/'forloop_experiment_phase20'
VALIDATE=SCREEN/'reference_validate_20261216_093242_836073.zip'
PROBE=SCREEN/'loop_probe_20261216_094825_060860.zip'
D4J=HOME/'defects4j-v3.0.0/framework/bin/defects4j'
MODELS={
    'qwen2.5:7b':'845dbda0ea48ed749caafd9e6037047aa19acfcfd82e704d7ca97d631a0b697e',
    'qwen2.5-coder:7b':'dae161e27b0e90dd1856c8bb3209201fd6736d8eb66298e75ed87571486f4364',
    'llama3.1:8b':'46e0c10c039e019119339687c3c1757cc81b9da49709a3b3924863ba87ca666e',
}
PRIMARY=('Closure-131','Closure-65','Lang-42','Math-79')
SUPPLEMENTARY=('Closure-120','Compress-23','JacksonDatabind-93','Math-33')
VARIANTS=('generic','loop_aware')
SEEDS=(42,43,44)
OPTIONS={'temperature':0.2,'num_ctx':8192,'num_predict':2200}
URL='http://127.0.0.1:11434'

# Bytecode declarations are obtained from the original compiled BUGGY
# checkout. Additional types are relevant production API types, not tests or
# reference inputs. Required target declaration is always retained.
TARGETS={
    'Closure-131':('com.google.javascript.rhino.TokenStream','isJSIdentifier',()),
    'Closure-65':('com.google.javascript.jscomp.CodeGenerator','strEscape',()),
    'Lang-42':('org.apache.commons.lang.Entities','escape',()),
    'Math-79':('org.apache.commons.math.util.MathUtils','distance',()),
    'Closure-120':('com.google.javascript.jscomp.ReferenceCollectingCallback$ReferenceCollection','isAssignedOnceInLifetime',(
        'com.google.javascript.jscomp.ReferenceCollectingCallback$Reference',
        'com.google.javascript.jscomp.ReferenceCollectingCallback$BasicBlock',
        'com.google.javascript.jscomp.Scope','com.google.javascript.rhino.Node')),
    'Compress-23':('org.apache.commons.compress.archivers.sevenz.Coders$LZMADecoder','decode',(
        'org.apache.commons.compress.archivers.sevenz.Coder','org.apache.commons.compress.archivers.sevenz.Coders')),
    'JacksonDatabind-93':('com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator','validateSubType',(
        'com.fasterxml.jackson.databind.type.TypeFactory','com.fasterxml.jackson.databind.JavaType','com.fasterxml.jackson.databind.DeserializationContext')),
    'Math-33':('org.apache.commons.math3.optimization.linear.SimplexTableau','dropPhase1Objective',(
        'org.apache.commons.math3.optimization.linear.LinearObjectiveFunction',
        'org.apache.commons.math3.optimization.linear.LinearConstraint','org.apache.commons.math3.optimization.linear.Relationship',
        'org.apache.commons.math3.optimization.GoalType')),
}

COMMON='''Generate Java unit tests for the focal method below. Use only the supplied production-code context, the Java standard library, and the accessible API signatures of this version. Infer expected externally observable behavior from the method's contract and surrounding source. Exercise representative normal and boundary inputs, plus exceptional inputs only where appropriate. Write meaningful assertions that could reveal incorrect behavior, not assertions that merely reproduce arbitrary implementation details.

Return exactly one Java source file, with the required package, containing public class GeneratedLoopTest extending junit.framework.TestCase. Use public void test...() methods, JUnit 3 assertions, valid Java 11 syntax, and imports that match this version. Make tests deterministic and self-contained. Do not use reflection, private members, external files, network access, subprocesses, native code, sleeps, environment modification, or test dependencies beyond JUnit and the production API. In-memory strings, arrays and streams are allowed. Do not modify production code. Return only the Java source code (a single Java code fence is acceptable).'''

LOOP_ADD='''Additionally, design tests specifically around the selected conventional for-loop in the focal method. When feasible, exercise zero iterations (distinguish bypass of the whole loop from zero body executions), exactly one iteration, and multiple iterations. Consider initialization, continuation conditions, updates, boundary values, early exits and values processed inside the loop. Use observable assertions to check correctness of the behavior produced by these paths. Do not invent infeasible iteration counts or rely on implementation edits to measure them.'''


def require(ok,msg):
    if not ok: raise RuntimeError(msg)


def sha(data): return hashlib.sha256(data).hexdigest()


def dump(path,obj): path.write_text(json.dumps(obj,indent=2,ensure_ascii=False)+'\n',encoding='utf-8')


def write_manifest(root):
    files=sorted(p for p in root.rglob('*') if p.is_file() and p.name!='SHA256SUMS.txt')
    (root/'SHA256SUMS.txt').write_text(''.join(f'{sha(p.read_bytes())}  {p.relative_to(root).as_posix()}\n' for p in files),encoding='utf-8')


def verify_manifest(root):
    manifest={}
    for line in (root/'SHA256SUMS.txt').read_text(encoding='utf-8').splitlines():
        digest,name=line.split('  ',1)
        p=PurePosixPath(name)
        require(not p.is_absolute() and '..' not in p.parts and name not in manifest,'Unsafe or duplicate manifest path')
        manifest[name]=digest
    actual={p.relative_to(root).as_posix() for p in root.rglob('*') if p.is_file() and p.name!='SHA256SUMS.txt'}
    require(set(manifest)==actual,'Prepared files differ from manifest')
    for name,digest in manifest.items():
        require(sha((root/name).read_bytes())==digest,'Prepared checksum mismatch: '+name)


def planned():
    # Model blocks avoid unnecessary reloads; case/repeat order and paired
    # treatment order are fixed before any inference and saved in protocol.
    rng=random.Random(20261216); models=list(MODELS); rng.shuffle(models)
    rows=[]
    for model in models:
        pairs=[(case,i,seed) for case in PRIMARY+SUPPLEMENTARY for i,seed in enumerate(SEEDS,1)]
        rng.shuffle(pairs)
        for case,rep,seed in pairs:
            variants=list(VARIANTS); rng.shuffle(variants)
            for variant in variants:
                rows.append({'trial':f'R{len(rows)+1:03d}','case':case,
                    'stratum':'primary' if case in PRIMARY else 'supplementary',
                    'model':model,'variant':variant,'repeat':rep,'seed':seed})
    require(len(rows)==144 and len({(r['case'],r['model'],r['variant'],r['seed']) for r in rows})==144,'Trial plan mismatch')
    return rows


def extract_focal(data,hint):
    text=data.decode('utf-8').replace('\r\n','\n'); lines=text.splitlines(keepends=True)
    start,end=int(hint['start']),int(hint['end'])
    require(1<=start<=end<=len(lines),'Bad audited source span')
    body=''.join(lines[start-1:end])
    require(re.search(r'\b'+re.escape(hint['name'])+r'\s*\(',body) is not None,'Focal method missing')
    # Include only immediately preceding Javadoc from the same buggy source.
    prior=''.join(lines[:start-1]); docs=list(re.finditer(r'/\*\*.*?\*/',prior,re.S))
    if docs and not prior[docs[-1].end():].strip() and len(docs[-1].group())<=2500:
        body=docs[-1].group()+'\n'+body
    return body


def truncate_signatures(text,target,limit):
    lines=text.splitlines(); require(len(lines)>1,'Missing class declarations')
    # Class declaration, focal overloads, fields and constructors are kept
    # before other declarations if a long class needs a bounded excerpt.
    first=lines[:2]; rest=lines[2:]
    declaration=re.search(r'\b(?:class|interface|enum)\s+([\w.$]+)',first[-1])
    declared=declaration[1] if declaration else ''
    def priority(line):
        if target and re.search(r'\b'+re.escape(target)+r'\s*\(',line): return 0
        if '(' not in line and line.strip().endswith(';'): return 1
        if re.search(r'\b(?:getInstance|instance|defaultInstance|constructType|construct|newInstance)\s*\(',line): return 2
        if declared and re.search(r'(?<![\w.$])'+re.escape(declared)+r'\s*\(',line): return 2
        return 3
    chosen=set(); used=sum(len(x)+1 for x in first)+50
    for i,line in sorted(enumerate(rest),key=lambda v:(priority(v[1]),v[0])):
        if used+len(line)+1<=limit:
            chosen.add(i); used+=len(line)+1
    out='\n'.join(first+[x for i,x in enumerate(rest) if i in chosen])
    if len(chosen)!=len(rest): out+='\n[Other declarations omitted for context limit.]'
    if target: require(re.search(r'\b'+re.escape(target)+r'\s*\(',out),'Target missing from accessible declarations')
    return out


def compose(case,variant,pkg,cls,method,source,api,loop_header):
    require(variant in VARIANTS,'Unknown prompt variant')
    extra='\n\n'+LOOP_ADD+'\nSelected loop header (from the supplied method): '+loop_header if variant=='loop_aware' else ''
    return (COMMON+extra+'\n\nRequired package: '+pkg+'\nFocal class: '+cls.replace('$','.')+'\nFocal method: '+method+
            '\n\nPRODUCTION SOURCE (focal method)\n'+source+
            '\n\nACCESSIBLE PRODUCTION API DECLARATIONS (same version)\n'+api+'\n')


def load_inputs():
    sys.path.insert(0,str(HOME))
    import forloop_pilot_phase19_screen as screen
    import forloop_pilot_phase19_validate as base
    screen.validate_repository()
    with zipfile.ZipFile(VALIDATE) as z:
        base.read_zip(z)
        curated=json.loads(z.read('curation.json'))
        summary=json.loads(z.read('summary.json'))
        require(summary['status_counts']=={'OFFICIAL_DIFFERENTIAL_CONFIRMED':8},'Official validation incomplete')
    with zipfile.ZipFile(PROBE) as z:
        base.read_zip(z)
        summary=json.loads(z.read('summary.json'))
        require(summary['official_preserved_both']==8 and summary['buggy_official_loop_reached']==8 and summary['direct_controls_confirmed']==4,'Loop probe incomplete')
        reported={r['case']:r for r in summary['cases']}
        require({c for c,r in reported.items() if r.get('direct_controls_confirmed')}==set(PRIMARY),'Primary control cohort mismatch')
    require(set(TARGETS)==set(PRIMARY+SUPPLEMENTARY)=={c for c,r in curated.items() if r['decision']=='VALIDATE'},'Cohort mismatch')
    return curated,base


def local_env():
    env=dict(os.environ,TZ='America/Los_Angeles',PATH=str(D4J.parent)+os.pathsep+os.environ.get('PATH',''))
    for tool,pat in [('java',r'version\s+"11(?:\.|\")'),('javac',r'\bjavac\s+11(?:\.|\s|$)')]:
        txt=subprocess.run([tool,'-version'],env=env,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,text=True,check=True,timeout=30).stdout
        require(re.search(pat,txt),tool+' is not Java 11: '+txt)
    return env


def prepare():
    curated,base=load_inputs(); env=local_env()
    prepared=ROOT/('prepared_'+datetime.now().strftime('%Y%m%d_%H%M%S_%f'))
    prepared.mkdir(parents=True); (prepared/'prompts').mkdir(); (prepared/'preparation_logs').mkdir()
    shutil.copyfile(Path(__file__),prepared/'runner.py')
    metas={}; prompt_hashes={}; review=[]
    for case in PRIMARY+SUPPLEMENTARY:
        rec=curated[case]; cls,method,related=TARGETS[case]; pkg=cls.rsplit('.',1)[0]
        work=SCREEN/rec['audit_directory']/'checkouts'/case/'b'; path=work/rec['source_file']; data=path.read_bytes()
        require(sha(data)==rec['b_source_sha256'],case+': original buggy source changed')
        focal=extract_focal(data,rec['b']['method_hint']); require(len(focal)<=7500,case+': focal method exceeds context budget')
        require(method==rec['b']['method_hint']['name'],case+': target differs from audited method')
        logs=prepared/'preparation_logs'/case; logs.mkdir(); binary_dir=logs/'bin_dir.txt'
        res=base.command([D4J,'export','-p','dir.bin.classes','-o',binary_dir],work,env,logs/'export.log',120)
        require(res['returncode']==0 and binary_dir.is_file(),case+': cannot export production class dir')
        rel=Path(binary_dir.read_text(encoding='utf-8').strip()); classes=(work/rel).resolve()
        require(classes.is_relative_to(work.resolve()) and classes.is_dir(),case+': unsafe or missing compiled class dir')
        pieces=[]; hashes={}; budget=max(3500,11000-len(focal));
        for i,name in enumerate((cls,)+related):
            classfile=classes/(name.replace('.','/')+'.class')
            if not classfile.is_file():
                require(i!=0,case+': missing focal classfile'); continue
            out=subprocess.run(['javap','-classpath',str(classes),'-package',name],cwd=work,env=env,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,timeout=30)
            (logs/(str(i)+'_javap.txt')).write_bytes(out.stdout)
            if out.returncode!=0:
                require(i!=0,case+': javap failed for focal class'); continue
            hashes[name]=sha(classfile.read_bytes()); signatures=out.stdout.decode('utf-8',errors='replace')
            remaining=budget-sum(len(x)+2 for x in pieces)
            if i>0 and remaining<300: break
            limit=min(4200 if i==0 else 1600,remaining)
            pieces.append(truncate_signatures(signatures,method if i==0 else '',limit))
        api='\n\n'.join(pieces)
        metas[case]={'stratum':'primary' if case in PRIMARY else 'supplementary','package':pkg,'class':cls,
            'focal_method':method,'focal_declaration':rec['b']['method_hint']['declaration'],'source_rel':rec['source_file'],
            'audit_directory':rec['audit_directory'],'buggy_source_sha256':rec['b_source_sha256'],
            'fixed_source_sha256':rec['f_source_sha256'],'buggy_loop':rec['b']['header'],'fixed_loop_anchor':rec['f']['loop_start'],
            'feasible_bins':[0,1,2] if case in PRIMARY else None,'buggy_classfile_sha256':hashes,
            'context_sha256':sha((focal+'\n'+api).encode('utf-8'))}
        for variant in VARIANTS:
            prompt=compose(case,variant,pkg,cls,method,focal,api,rec['b']['header']).encode('utf-8')
            require(len(prompt)<=15500,case+': prompt exceeds fixed byte budget')
            name=f'{case}__{variant}.txt'; (prepared/'prompts'/name).write_bytes(prompt); prompt_hashes[name]=sha(prompt)
            review.append('\n===== '+case+' | '+variant+' =====\n'+prompt.decode('utf-8'))
        print('PREPARED',case,metas[case]['stratum'],'prompt bytes',*[len((prepared/'prompts'/f'{case}__{v}.txt').read_bytes()) for v in VARIANTS],flush=True)
    protocol={'phase':'20_heldout_main_experiment','design':'paired generic vs loop-aware prompts, identical buggy source and API context',
        'selection_rule':'All eight previously validated source cases; primary loop-coverage analysis restricted to four with proven 0/1/multiple reference controls. Supplementary cases reported separately; no outcome-driven exclusions.',
        'claim_limits':'Small selected sample, prior observed prompt exposure screened, training exposure unknown. Pilot phases not pooled with this experiment. No repaired tests in primary evaluation.',
        'primary':list(PRIMARY),'supplementary':list(SUPPLEMENTARY),'models':MODELS,'variants':list(VARIANTS),'seeds':list(SEEDS),
        'options':OPTIONS,'planned_requests':144,'order_seed':20261216,'prompt_hashes':prompt_hashes,'cases':metas,
        'validation_archive_sha256':sha(VALIDATE.read_bytes()),'probe_archive_sha256':sha(PROBE.read_bytes()),
        'analysis_plan':{'primary_loop_coverage':'fixed selected loop, distinct feasible bins hit / 3; report conditional on measurement with eligibility counts, plus paired measured comparison',
            'bug_detection':'same unmodified test passes fixed, fails buggy, then review failure cause against patch; report planned-denominator and fixed-pass denominator separately for each stratum',
            'compile_and_pass':'all planned requests denominators including format/API failures','line_branch':'class/focal metrics when available, measured eligibility reported separately',
            'statistics':'descriptive case/model/variant and matched paired differences; no population superiority claim from small selected sample'}}
    dump(prepared/'protocol.json',protocol); dump(prepared/'trial_plan.json',planned())
    (prepared/'Prompt_Review.txt').write_text('\n'.join(review)+'\n',encoding='utf-8')
    write_manifest(prepared)
    downloads=Path('/mnt/c/Users/Admin/Downloads')
    print('PREPARE_OK: 8 cases, 16 frozen prompts, 144 planned requests; no model inference.',flush=True)
    print('PREPARED_DIR:',prepared,flush=True)
    if downloads.is_dir():
        p=downloads/('Phase20_'+prepared.name+'_Prompt_Review.txt'); shutil.copyfile(prepared/'Prompt_Review.txt',p); print('PROMPT_REVIEW:',p,flush=True)
    print('NEXT_COMMAND: python3 '+str(HOME/'forloop_pilot_phase20_main.py')+' --generate --prepared-dir '+str(prepared),flush=True)


def api_call(path,payload=None,timeout=60):
    data=None if payload is None else json.dumps(payload).encode('utf-8')
    req=urllib.request.Request(URL+path,data=data,headers={'Content-Type':'application/json'} if data else {})
    with urllib.request.urlopen(req,timeout=timeout) as response:
        return json.loads(response.read())


def extract_java(raw,pkg):
    raw=raw.strip(); blocks=re.findall(r'```(?:java)?[ \t]*\r?\n([\s\S]*?)```',raw,flags=re.I)
    if blocks:
        if len(blocks)!=1: return None,'PACKAGE_OR_FORMAT_REVIEW',0
        code=blocks[0].strip()+'\n'
    else:
        code=raw+'\n'
    # A source may still have compilation or safety problems; this is format
    # screening only. Preserve original extracted code, never repair it.
    package=re.search(r'^\s*package\s+([\w.]+)\s*;',code,re.M)
    count=len(re.findall(r'\bpublic\s+void\s+test\w*\s*\(',code))
    klass=re.search(r'\bpublic\s+class\s+GeneratedLoopTest\b',code)
    if not package or package[1]!=pkg or not klass or count==0:
        return code,'PACKAGE_OR_FORMAT_REVIEW',count
    if not re.match(r'\s*(?://[^\n]*\n|/\*[\s\S]*?\*/\s*)*package\s+',code):
        return code,'PACKAGE_OR_FORMAT_REVIEW',count
    return code,'PENDING_HUMAN_REVIEW',count


def generate(prepared):
    prepared=prepared.expanduser().resolve(); require(prepared.is_dir() and prepared.is_relative_to(ROOT.resolve()),'Prepared directory must be under Phase20 root')
    verify_manifest(prepared); protocol=json.loads((prepared/'protocol.json').read_text(encoding='utf-8')); rows=json.loads((prepared/'trial_plan.json').read_text(encoding='utf-8'))
    require(sha((prepared/'runner.py').read_bytes())==sha(Path(__file__).read_bytes()),'Runner differs from frozen preparation')
    require(rows==planned() and protocol['models']==MODELS and protocol['options']==OPTIONS and protocol['planned_requests']==144,'Frozen design mismatch')
    for name,h in protocol['prompt_hashes'].items(): require(sha((prepared/'prompts'/name).read_bytes())==h,'Prompt hash mismatch: '+name)
    curated,_=load_inputs(); local_env()
    require(protocol['validation_archive_sha256']==sha(VALIDATE.read_bytes()) and protocol['probe_archive_sha256']==sha(PROBE.read_bytes()),'Curation evidence changed')
    for c,meta in protocol['cases'].items():
        path=SCREEN/meta['audit_directory']/'checkouts'/c/'b'/meta['source_rel']
        require(sha(path.read_bytes())==meta['buggy_source_sha256']==curated[c]['b_source_sha256'],'Buggy source changed: '+c)
    tags=api_call('/api/tags'); observed={m['name']:m['digest'] for m in tags['models']}
    require(all(observed.get(m)==d for m,d in MODELS.items()),'Ollama model digest mismatch')
    version=api_call('/api/version')
    marker=ROOT/(prepared.name+'_generation_started.json')
    require(not marker.exists(),'This preparation has already started a generation; no silent retry')
    # Create a new run and a one-time marker before sending any request.
    root=ROOT/('generate_'+datetime.now().strftime('%Y%m%d_%H%M%S_%f')); root.mkdir()
    # Marker outside the immutable prepared directory to keep its manifest valid.
    with marker.open('x',encoding='utf-8') as f: json.dump({'generation_dir':str(root)},f)
    shutil.copyfile(prepared/'protocol.json',root/'protocol.json'); shutil.copyfile(prepared/'trial_plan.json',root/'trial_plan.json'); shutil.copyfile(Path(__file__),root/'runner.py')
    dump(root/'environment.json',{'models':{m:observed[m] for m in MODELS},'ollama_version':version,'options':OPTIONS,'prepared_manifest_sha256':sha((prepared/'SHA256SUMS.txt').read_bytes()),'runner_sha256':sha(Path(__file__).read_bytes())})
    fields=list(rows[0])+['status','source_sha256','test_count','elapsed_seconds','error']
    out=[]; reviews={m:[] for m in MODELS}
    print('PREFLIGHT_OK: frozen 144-trial plan; pinned models verified. No test execution.',flush=True)
    with (root/'generation.csv').open('w',encoding='utf-8-sig',newline='') as f:
        writer=csv.DictWriter(f,fieldnames=fields); writer.writeheader(); f.flush()
        for row in rows:
            t=row['trial']; dest=root/t; dest.mkdir(); name=f"{row['case']}__{row['variant']}.txt"; prompt=(prepared/'prompts'/name).read_bytes()
            (dest/'prompt.txt').write_bytes(prompt); request={'model':row['model'],'prompt':prompt.decode('utf-8'),'stream':False,'options':dict(OPTIONS,seed=row['seed']),'keep_alive':'10m'}
            dump(dest/'request.json',request); record=dict(row,status='GENERATION_ERROR',source_sha256='',test_count=0,error=''); start=time.monotonic()
            try:
                response=api_call('/api/generate',request,timeout=600); dump(dest/'response.json',response)
                raw=response.get('response',''); (dest/'raw.txt').write_text(raw,encoding='utf-8')
                require(response.get('done') is True,'Ollama response incomplete')
                code,status,count=extract_java(raw,protocol['cases'][row['case']]['package']); record['status']=status; record['test_count']=count
                if code is not None:
                    data=code.encode('utf-8'); (dest/'GeneratedLoopTest.java').write_bytes(data); record['source_sha256']=sha(data)
                reviews[row['model']].append(f"\n===== {t} | {row['case']} | {row['variant']} | repeat {row['repeat']} =====\nSTATUS: {status}\nSHA256: {record['source_sha256']}\n"+(code if code is not None else raw))
            except (OSError,ValueError,RuntimeError) as exc:
                record['error']=str(exc); reviews[row['model']].append(f'\n===== {t} =====\nGENERATION_ERROR: {exc}\n')
            record['elapsed_seconds']=round(time.monotonic()-start,3); writer.writerow(record); f.flush(); out.append(record)
            print(t,row['case'],row['model'],row['variant'],row['repeat'],record['status'],flush=True)
    from collections import Counter
    dump(root/'summary.json',{'planned':len(rows),'recorded':len(out),'status_counts':dict(Counter(r['status'] for r in out)),'generated_code_executed':False})
    downloads=Path('/mnt/c/Users/Admin/Downloads')
    for model,parts in reviews.items():
        name='Phase20_Review_'+model.replace(':','_')+'.txt'; p=root/name; p.write_text('\n'.join(parts)+'\n',encoding='utf-8')
        if downloads.is_dir(): shutil.copyfile(p,downloads/(root.name+'_'+name))
    write_manifest(root); archive=root.with_suffix('.zip')
    with zipfile.ZipFile(archive,'w',compression=zipfile.ZIP_DEFLATED) as z:
        for p in sorted(root.rglob('*')):
            if p.is_file(): z.write(p,p.relative_to(root).as_posix())
    print('NO_GENERATED_CODE_EXECUTED',flush=True); print('LOCAL_ZIP:',archive,flush=True)
    if downloads.is_dir():
        p=downloads/('phase20_'+archive.name); shutil.copyfile(archive,p); print('DOWNLOADS_ZIP:',p,flush=True)


def selftest():
    rows=planned(); assert len(rows)==144 and sum(r['stratum']=='primary' for r in rows)==72
    header='for (int i=0;i<n;i++)'
    g=compose('A','generic','a','a.B','m','void m() {}','class a.B {}',header); l=compose('A','loop_aware','a','a.B','m','void m() {}','class a.B {}',header)
    assert l.replace('\n\n'+LOOP_ADD+'\nSelected loop header (from the supplied method): '+header,'')==g
    code='package a;\npublic class GeneratedLoopTest extends junit.framework.TestCase {public void testA() {}}'
    assert extract_java('```java\n'+code+'\n```','a')[1:] == ('PENDING_HUMAN_REVIEW',1)
    assert extract_java(code,'b')[1]=='PACKAGE_OR_FORMAT_REVIEW'
    assert extract_java('```java\n'+code+'\n```\n```java\n'+code+'\n```','a')[0] is None
    assert 'distance(' in truncate_signatures('Compiled from "A.java"\npublic class a.A {\n  public static double distance(int[], int[]);\n}', 'distance',500)
    print('SELFTEST_OK: 144 paired requests, prompt contrast, Java format screening, declaration excerpts. No Ollama or Java execution.')


if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__); g=p.add_mutually_exclusive_group(required=True)
    g.add_argument('--selftest',action='store_true'); g.add_argument('--prepare',action='store_true'); g.add_argument('--generate',action='store_true'); p.add_argument('--prepared-dir',type=Path)
    a=p.parse_args()
    if a.selftest: selftest()
    elif a.prepare: prepare()
    else:
        p.error('--generate requires --prepared-dir') if not a.prepared_dir else generate(a.prepared_dir)
