#!/usr/bin/env python3
"""Phase 20 fixed-version focal line/branch and primary selected-loop coverage.

Runs unchanged approved tests in the pinned Bubblewrap executor. JaCoCo uses
original compiled classes; loop bins use a separately compiled, audited overlay.
No model calls, test repair, or modification of the original project checkouts.
"""
import argparse
import collections
import csv
import datetime
import hashlib
import importlib.util
import io
import json
import os
from pathlib import Path
import re
import shutil
import stat
import sys
import tempfile
import xml.etree.ElementTree as ET
import zipfile

HOME=Path.home()
ROOT=HOME/'forloop_experiment_phase20'
SCREEN=HOME/'forloop_pilot_phase19_screen'
EVAL=ROOT/'isolated_evaluate_20261216_112511_379414.zip'
EVAL_SHA='19fb24efb619ad8787b8d5b56bcdda88a4cce99d5cf5cfd93a88cfc16dc3aeda'
EVAL_RUNNER_SHA='08af81a1e92d411ac7b6f28e786d951268bf8b8836015015738a4af39a727add'
PROBE=SCREEN/'loop_probe_20261216_094825_060860.zip'
PROBE_SHA='0b6d309bed437875f326ea33ef1a9b05ef71639b5929479c1d73a72229ce8f96'
COVERAGE_RUNNER_SHA='951cef46c0f82882a17ea1b72f16fd8f808443c57d7ba944a3dbcb8270aab986'
AGENT=HOME/'defects4j-v3.0.0/framework/lib/test_generation/generation/randoop-4.3.3/jacocoagent.jar'
CLI=HOME/'jacoco_tools/jacococli.jar'
AGENT_SHA='115e8e6e6593ca3a9892dfef695df4d487c706e59e71e64dc0ab95716ee02622'
CLI_SHA='594c01125b84864a7fc5a9efab19b71b7de36b27346863f6d7cd0cd45400ceb0'
PRIMARY=('Closure-131','Closure-65','Lang-42','Math-79')
TARGETS={
 'Closure-131':('com/google/javascript/rhino/TokenStream','isJSIdentifier','(Ljava/lang/String;)Z'),
 'Closure-65':('com/google/javascript/jscomp/CodeGenerator','strEscape','(Ljava/lang/String;CLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/nio/charset/CharsetEncoder;)Ljava/lang/String;'),
 'Lang-42':('org/apache/commons/lang/Entities','escape','(Ljava/io/Writer;Ljava/lang/String;)V'),
 'Math-79':('org/apache/commons/math/util/MathUtils','distance','([I[I)D'),
 'Closure-120':('com/google/javascript/jscomp/ReferenceCollectingCallback$ReferenceCollection','isAssignedOnceInLifetime','()Z'),
 'Compress-23':('org/apache/commons/compress/archivers/sevenz/Coders$LZMADecoder','decode','(Ljava/io/InputStream;Lorg/apache/commons/compress/archivers/sevenz/Coder;[B)Ljava/io/InputStream;'),
 'JacksonDatabind-93':('com/fasterxml/jackson/databind/jsontype/impl/SubTypeValidator','validateSubType','(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)V'),
 'Math-33':('org/apache/commons/math3/optimization/linear/SimplexTableau','dropPhase1Objective','()V'),
}
METRICS=['line_covered','line_missed','line_percent','branch_covered','branch_missed','branch_percent']
CLASS_METRICS=['class_'+k for k in METRICS]
LOOP_METRICS=['encounters','zero_encounters','one_encounters','multiple_encounters','not_reached','observed_bins','feasible_bins','covered_bins','total_feasible_bins','loop_percent']


def require(ok,msg):
    if not ok: raise RuntimeError(msg)


def sha(data): return hashlib.sha256(data).hexdigest()


def dump(path,data): path.write_text(json.dumps(data,indent=2,ensure_ascii=False)+'\n',encoding='utf-8')


def rows(data): return list(csv.DictReader(io.StringIO(data.decode('utf-8-sig'))))


def csvout(path,data,fields):
    with path.open('w',encoding='utf-8-sig',newline='') as f:
        w=csv.DictWriter(f,fieldnames=fields); w.writeheader(); w.writerows(data)


def load_module(name,path,expected):
    require(path.is_file() and sha(path.read_bytes())==expected,'Pinned runner changed: '+str(path))
    spec=importlib.util.spec_from_file_location(name,path); require(spec and spec.loader,'Unable to import '+name)
    mod=importlib.util.module_from_spec(spec); spec.loader.exec_module(mod); return mod


def class_counters(xml,target):
    cls=ET.parse(xml).getroot().find(f'.//class[@name="{target[0]}"]')
    require(cls is not None,'Focal class missing from JaCoCo XML')
    out={}
    for kind in ('LINE','BRANCH'):
        c=cls.find(f'counter[@type="{kind}"]'); require(c is not None,'Class counter missing: '+kind)
        a,b=int(c.get('covered')),int(c.get('missed')); require(a>=0 and b>=0 and a+b>0,'Invalid class counter')
        out.update({'class_'+kind.lower()+'_covered':a,'class_'+kind.lower()+'_missed':b,'class_'+kind.lower()+'_percent':100*a/(a+b)})
    return out


def loop_metrics(observed):
    require(all(isinstance(x,int) and x>=0 for x in observed),'Invalid loop events')
    bins={min(x,2) for x in observed}
    return dict(encounters=len(observed),zero_encounters=observed.count(0),one_encounters=observed.count(1),
        multiple_encounters=sum(x>=2 for x in observed),not_reached=not observed,observed_bins=';'.join(map(str,sorted(bins))),
        feasible_bins='0;1;2',covered_bins=len(bins),total_feasible_bins=3,loop_percent=100*len(bins)/3)


def trace_values(path):
    if not path.exists(): return []
    s=path.lstat(); require(stat.S_ISREG(s.st_mode) and 0<s.st_size<=8*1024*1024,'Invalid loop trace file')
    values=path.read_text(encoding='ascii').splitlines()
    require(all(re.fullmatch(r'\d+',s) for s in values),'Malformed loop trace')
    return list(map(int,values))


def collect(evaluator,root):
    require(EVAL.is_file() and sha(EVAL.read_bytes())==EVAL_SHA,'Evaluation archive differs from reviewed artifact')
    with zipfile.ZipFile(EVAL) as ev:
        evaluator.check_zip(ev)
        require(json.loads(ev.read('smoke_summary.json'))=={'confirmed':32,'planned':32},'Prior isolation controls incomplete')
        require(sha(ev.read('runner.py'))==EVAL_RUNNER_SHA,'Evaluation runner mismatch')
        review=root/'review_manifest.json'; review.write_bytes(ev.read('review_manifest.json'))
        protocol,gen,reviewed,sources,_,old=evaluator.check_inputs(review)
        require(json.loads(ev.read('protocol.json'))==protocol,'Frozen protocol differs')
        erows=rows(ev.read('evaluation.csv')); require(len(erows)==len(gen)==144,'Planned denominator mismatch')
        records=[]
        for r,g in zip(erows,gen):
            t=r['trial']; require(all(r[k]==g[k] for k in ('trial','case','model','stratum','variant','repeat','seed','source_sha256')),'Trial metadata differs: '+t)
            require(r['review_disposition']==reviewed[t]['disposition'],'Review disposition differs: '+t)
            if t in sources:
                require(all(ev.read(t+'/'+v+'/GeneratedLoopTest.java')==sources[t] for v in 'bf'),'Executed source differs: '+t)
            else: require(r['fixed_status']==r['buggy_status']=='NOT_RUN','Unapproved test was executed')
            prior=None; src=None
            if r['fixed_status'] in ('PASS','FAIL'):
                require(t in sources,'Unexpected eligible row')
                prior=json.loads(ev.read(t+'/f/result.json')); src=sources[t]
                require(prior['compiled'] and prior['status']==r['fixed_status'] and prior['tests']==int(g['test_count'])==int(r['fixed_tests']),'Prior result mismatch: '+t)
            records.append((r,src,prior))
        eligible=collections.Counter(r['stratum'] for r,s,_ in records if s is not None)
        require(eligible=={'primary':41,'supplementary':3},'Unexpected eligible totals: '+str(eligible))
        cp={c:json.loads(ev.read(f'classpath/{c}/f/effective.json')) for c in protocol['cases']}
        # Exact differential case and source/trace previously inspected.
        cand=[r for r,_,_ in records if r['fixed_status']=='PASS' and r['buggy_status']=='FAIL']
        require([r['trial'] for r in cand]==['R134'],'Unexpected differential set')
        b=ev.read('R134/b/junit.log').decode('utf-8'); f=ev.read('R134/f/junit.log').decode('utf-8'); source=sources['R134'].decode('utf-8')
        meta=protocol['cases']['Lang-42']; work=SCREEN/meta['audit_directory']/'checkouts'/'Lang-42'
        buggy=(work/'b'/meta['source_rel']).read_text(encoding='utf-8'); fixed=(work/'f'/meta['source_rel']).read_text(encoding='utf-8')
        require('testEscapeWithUnicodeChar' in b and 'expected:<&#[12851]2;> but was:<&#[55357;&#5683]2;>' in b and 'OK (9 tests)' in f and 'assertEquals("&#128512;"' in source,'Causal review evidence differs')
        require('char c = str.charAt(i);' in buggy and 'int c = Character.codePointAt(str, i);' in fixed and 'c >= 0x010000 && i < len - 1' in fixed,'Reviewed patch evidence differs')
        dump(root/'causal_review.json',{'candidate':'R134','case':'Lang-42','model':'qwen2.5:7b','variant':'loop_aware','repeat':3,
             'source_sha256':cand[0]['source_sha256'],'buggy_tests':9,'buggy_failures':1,'buggy_errors':0,'fixed_tests':9,'fixed_failures':0,'fixed_errors':0,
             'failed_test':'testEscapeWithUnicodeChar','expected':'&#128512;','buggy_observed':'&#55357;&#56832;',
             'causal_assessment':'CONFIRMED_LOOP_RELATED_DIFFERENTIAL','reason':'Buggy escape loop processes UTF-16 surrogate code units independently. Fixed loop reads a full Unicode code point and advances across both units. The failing assertion checks exactly this behavior. Same exact test passed fixed and failed buggy, not a compile/error artifact.',
             'reviewer':'assistant-assisted source and logged assertion review; not independent human-expert certification','evaluation_archive_sha256':EVAL_SHA})
    return protocol,records,cp,old


def verify_classpaths(root,cp,protocol):
    out={}
    for c,data in cp.items():
        require(data.get('no_checkout_root_or_benchmark_test_classes_mounted') is True,'Prior classpath isolation not established')
        mounts=[tuple(m) for m in data['mounts']]; require(mounts,'Empty original classpath')
        meta=protocol['cases'][c]; work=(SCREEN/meta['audit_directory']/'checkouts'/c/'f').resolve()
        require(Path(mounts[0][0]).resolve().is_relative_to(work) and Path(mounts[0][0]).resolve()!=work,'Production path invalid')
        for host,dest in mounts:
            p=Path(host); q=p.resolve(); require(q.is_relative_to(HOME.resolve()) and q.exists(),'Missing/unsafe classpath: '+host)
            require(dest=='/deps/'+q.relative_to(HOME.resolve()).as_posix(),'Classpath mapping differs: '+host)
            if p.is_file(): require(data['dependency_jar_sha256'].get(host)==sha(p.read_bytes()),'Dependency changed: '+host)
        cls=Path(mounts[0][0])/(TARGETS[c][0]+'.class')
        require(cls.is_file() and sha(cls.read_bytes())==data['focal_classfile_sha256'],'Fixed focal class changed: '+c)
        dest=root/'classpath'/c; dest.mkdir(parents=True); dump(dest/'effective.json',data)
        out[c]=mounts
    return out


def load_probe(evaluator,protocol,root):
    require(PROBE.is_file() and sha(PROBE.read_bytes())==PROBE_SHA,'Loop probe differs from frozen evidence')
    result={}
    with zipfile.ZipFile(PROBE) as z:
        evaluator.check_zip(z); summary=json.loads(z.read('summary.json'))
        require(summary['direct_controls_confirmed']==4 and {r['case'] for r in summary['cases'] if r.get('direct_controls_confirmed')}==set(PRIMARY),'Reference loop controls not confirmed')
        for c in PRIMARY:
            rec=json.loads(z.read(c+'/f/result.json')); original=protocol['cases'][c]['fixed_source_sha256']
            altered=z.read(c+'/f/instrumented_focal.java'); control=z.read(c+'/f/Phase19FixedLoopControl.java')
            require(rec['original_sha256']==original and rec['instrumented_sha256']==sha(altered),'Instrumented source mismatch: '+c)
            require(rec['selected_loop']['loop_start']==protocol['cases'][c]['fixed_loop_anchor'] and rec['bins']['status']=='PASS' and rec['bins']['exact_bins_test'],'Control anchor/outcome mismatch: '+c)
            require(control.count(b'public void testFault()')==1,'Unexpected trusted control structure')
            # Run the existing three-bin reference test alone. This affects only
            # the handwritten fixture, never any generated test source.
            bins=control.replace(b'public void testFault()',b'public void referenceFault()',1)
            result[c]={'instrumented':altered,'control':bins,'instrumented_sha256':sha(altered)}
    dump(root/'loop_probe_integrity.json',{'archive_sha256':PROBE_SHA,'instrumented_sha256':{c:r['instrumented_sha256'] for c,r in result.items()}})
    return result


def measure_coverage(cov,iso,info,cp,case,source,classname,logs,prior):
    result=cov.measure_one(iso,info,cp[case],case,source,classname,logs,prior,AGENT,CLI)
    result.update(class_counters(logs/'coverage.xml',TARGETS[case])); dump(logs/'all_counters.json',result)
    return result


def negative_source(pkg,classname):
    net=os.readlink('/proc/self/ns/net')
    body=('assertFalse(new java.io.File("/mnt/c").exists()); assertFalse(new java.io.File('+json.dumps(str(HOME))+').exists()); '
          'assertFalse(java.nio.file.Files.readSymbolicLink(java.nio.file.Paths.get("/proc/self/ns/net")).toString().equals('+json.dumps(net)+'));')
    return (f'package {pkg};\npublic class {classname} extends junit.framework.TestCase {{public void testControl() throws Exception {{{body}}}}}\n').encode()


def coverage_controls(cov,iso,info,root,cp,protocol,probe):
    prior=dict(status='PASS',tests=1,failures=0,errors=0); records=[]; ok={}
    for c in TARGETS:
        entries=[('negative',negative_source(protocol['cases'][c]['package'],'Phase20CoverageNegative'),'Phase20CoverageNegative')]
        if c in PRIMARY: entries.append(('positive',probe[c]['control'],'Phase19FixedLoopControl'))
        case_ok=True
        for label,src,cls in entries:
            r=dict(case=c,control=label,confirmed=False,error='',**dict.fromkeys(METRICS+CLASS_METRICS,''))
            try:
                result=measure_coverage(cov,iso,info,cp,c,src,cls,root/'coverage_controls'/c/label,prior); r.update(result)
                r['confirmed']=(r['line_percent']==r['branch_percent']==0.0) if label=='negative' else (r['line_percent']>0 and r['branch_percent']>0)
                if not r['confirmed']:r['error']='Unexpected reference coverage'
            except Exception as exc:r['error']=str(exc)
            case_ok &= bool(r['confirmed']); records.append(r)
            print('COVERAGE_CONTROL',c,label,r['confirmed'],r['error'],flush=True)
        ok[c]=case_ok
    csvout(root/'coverage_controls.csv',records,list(records[0])); print('COVERAGE_REFERENCE_CONTROLS:',sum(r['confirmed'] for r in records),'OF',len(records),flush=True)
    return ok


def compile_overlay(iso,info,cp,case,source,meta,root,overlay):
    root.mkdir(parents=True); name=Path(meta['source_rel']).name; src=root/name; src.write_bytes(source)
    java=str(Path(info['javac']).resolve()); require(java.startswith('/usr/'),'Compiler outside mounted system tree')
    rc,text=iso.isolated_run(iso.sandbox(cp[case])+['--ro-bind',str(src),'/source/'+name,'--bind',str(overlay),'/overlay',java,
         '-J-Xmx512m','-J-XX:ActiveProcessorCount=2','-proc:none','-encoding','UTF-8','-cp',':'.join(d for _,d in cp[case]),'-d','/overlay','/source/'+name],root/'compile.log')
    require(rc==0,'Instrumented source compilation failed: '+case)
    cls=overlay/(TARGETS[case][0]+'.class'); require(cls.is_file(),'Instrumented focal class absent')
    dump(root/'instrumented_class.json',{'source_sha256':sha(source),'focal_class_sha256':sha(cls.read_bytes())})


def run_loop(iso,info,cp,case,pkg,source,classname,logs,overlay,prior):
    logs.mkdir(parents=True); src=logs/(classname+'.java'); src.write_bytes(source)
    java=str(Path(info['java']).resolve()); javac=str(Path(info['javac']).resolve())
    require(java.startswith('/usr/') and javac.startswith('/usr/'),'Java paths outside mounted system tree')
    cmd=iso.sandbox(cp[case]); classpath=':'.join(d for _,d in cp[case]); results={}
    with tempfile.TemporaryDirectory(prefix='phase20_loop_') as temp:
        t=Path(temp); classes=t/'classes'; classes.mkdir(); trace=t/'trace'; trace.mkdir()
        rc,text=iso.isolated_run(cmd+['--ro-bind',str(src),'/source/'+src.name,'--bind',str(classes),'/classes',javac,
             '-J-Xmx512m','-J-XX:ActiveProcessorCount=2','-proc:none','-encoding','UTF-8','-cp',classpath,'-d','/classes','/source/'+src.name],logs/'compile.log')
        require(rc==0,'Test recompilation failed')
        for mode in ('original','instrumented'):
            extra=[]; run_cp='/classes:'+classpath
            if mode=='instrumented':
                extra=['--ro-bind',str(overlay),'/overlay','--bind',str(trace),'/trace','--setenv','FORLOOP_PHASE19_TRACE','/trace/iterations.txt']
                run_cp='/classes:/overlay:'+classpath
            rc,text=iso.isolated_run(cmd+['--ro-bind',str(classes),'/classes']+extra+[java,'-Xmx512m','-XX:ActiveProcessorCount=2',
                 '-Duser.timezone=America/Los_Angeles','-Djava.awt.headless=true','-cp',run_cp,'junit.textui.TestRunner',pkg+'.'+classname],logs/(mode+'.log'))
            status,n,f,e=iso.base.junit_result(rc,text,prior['tests']); results[mode]=dict(status=status,tests=n,failures=f,errors=e)
            require(results[mode]=={k:prior[k] for k in results[mode]},'JUnit outcome differs from prior: '+mode+' '+str(results[mode]))
        path=trace/'iterations.txt'; observed=trace_values(path)
        (logs/'iterations.txt').write_text(''.join(str(x)+'\n' for x in observed),encoding='ascii')
    require(src.read_bytes()==source,'Test source changed'); dump(logs/'rerun_results.json',results)
    dump(logs/'loop_metrics.json',loop_metrics(observed)); return observed


def loop_controls(iso,info,cp,root,protocol,probe,overlays):
    prior=dict(status='PASS',tests=1,failures=0,errors=0); records=[]; ok={}
    for c in PRIMARY:
        pkg=protocol['cases'][c]['package']; case_ok=True
        for label,src,cls,expected in [('not_reached',negative_source(pkg,'Phase20LoopNegative'),'Phase20LoopNegative',[]),
            ('bins',probe[c]['control'],'Phase19FixedLoopControl',[0,1,3])]:
            r=dict(case=c,control=label,expected=json.dumps(expected),observed='',confirmed=False,error='')
            try:
                require(c in overlays,'Instrumented overlay was not compiled')
                observed=run_loop(iso,info,cp,c,pkg,src,cls,root/'loop_controls'/c/label,overlays[c],prior)
                r['observed']=json.dumps(observed); r['confirmed']=observed==expected
                if not r['confirmed']:r['error']='Unexpected reference iteration sequence'
            except Exception as exc:r['error']=str(exc)
            records.append(r); case_ok &= bool(r['confirmed']); print('LOOP_CONTROL',c,label,r['observed'],r['confirmed'],r['error'],flush=True)
        ok[c]=case_ok
    csvout(root/'loop_controls.csv',records,list(records[0])); print('LOOP_REFERENCE_CONTROLS:',sum(r['confirmed'] for r in records),'OF',len(records),flush=True)
    return ok


def measure():
    sys.path.insert(0,str(HOME))
    evaluator=load_module('phase20_eval_for_measure',HOME/'forloop_pilot_phase20_evaluate.py',EVAL_RUNNER_SHA)
    cov=load_module('phase17_pinned_coverage_for_phase20',HOME/'forloop_pilot_phase17_coverage_retry.py',COVERAGE_RUNNER_SHA)
    require(AGENT.is_file() and CLI.is_file() and sha(AGENT.read_bytes())==AGENT_SHA and sha(CLI.read_bytes())==CLI_SHA,'Pinned JaCoCo tools differ or missing')
    require(shutil.which('bwrap'),'Bubblewrap missing')
    binary=shutil.which('defects4j'); require(binary and Path(binary).resolve()==(HOME/'defects4j-v3.0.0/framework/bin/defects4j').resolve(),'Pinned Defects4J PATH required')
    root=ROOT/('isolated_measure_'+datetime.datetime.now().strftime('%Y%m%d_%H%M%S_%f')); root.mkdir(parents=True)
    shutil.copyfile(Path(__file__),root/'runner.py')
    try:
        protocol,records,prior_cp,old=collect(evaluator,root)
        print('EVIDENCE_INTEGRITY_OK: 144 rows; 44 coverage eligible, 41 primary loop eligible; R134 causal evidence matched.',flush=True)
        iso=evaluator.load_executor(root,old); info=iso.base.environment(root)
        require(all(info.get(k) for k in ('java11','javac11','pinned_d4j')),'Environment mismatch')
        info['phase']='20_isolated_coverage_and_loop_measurement'; dump(root/'environment.json',info)
        cp=verify_classpaths(root,prior_cp,protocol); probe=load_probe(evaluator,protocol,root)
        # Original pinned measurement function uses these module attributes for
        # case names and descriptors. Limit changes to this process only.
        cov.TARGETS=TARGETS; iso.gen.CASES={c:(c.rsplit('-',1)[0],int(c.rsplit('-',1)[1]),m['package']) for c,m in protocol['cases'].items()}
        dump(root/'measurement_design.json',{'evaluation_archive_sha256':EVAL_SHA,'probe_archive_sha256':PROBE_SHA,'coverage_runner_sha256':COVERAGE_RUNNER_SHA,
            'agent_sha256':AGENT_SHA,'cli_sha256':CLI_SHA,'focal_method_descriptors':TARGETS,'primary':list(PRIMARY),'feasible_bins':{c:[0,1,2] for c in PRIMARY},
            'denominators':'44 fixed PASS/FAIL rows eligible for focal line/branch; 41 primary fixed PASS/FAIL rows eligible for selected-loop coverage. Report all 144 attempts, missing is not zero. A reached loop with zero body entries differs from bypass.'})
        cov_ok=coverage_controls(cov,iso,info,root,cp,protocol,probe)
        with tempfile.TemporaryDirectory(prefix='phase20_overlays_') as tmp:
            overlays={}; overlay_errors={}
            for c in PRIMARY:
                ov=Path(tmp)/c; ov.mkdir()
                try:
                    compile_overlay(iso,info,cp,c,probe[c]['instrumented'],protocol['cases'][c],root/'instrumentation'/c,ov); overlays[c]=ov
                except Exception as exc:overlay_errors[c]=str(exc); print('OVERLAY_BLOCKED',c,str(exc),flush=True)
            dump(root/'overlay_errors.json',overlay_errors)
            loop_ok=loop_controls(iso,info,cp,root,protocol,probe,overlays)
            out=[]
            for r,src,prior in records:
                c,t=r['case'],r['trial']; row={k:r[k] for k in ('trial','case','stratum','model','variant','repeat','seed','source_sha256','fixed_status','buggy_status','classification')}
                row.update(coverage_status='NOT_MEASURED_PRIOR_INELIGIBLE',coverage_error='',loop_status='NOT_MEASURED_SUPPLEMENTARY' if c not in PRIMARY else 'NOT_MEASURED_PRIOR_INELIGIBLE',loop_error='',**dict.fromkeys(METRICS+CLASS_METRICS+LOOP_METRICS,''))
                if src is not None:
                    if not cov_ok[c]:row['coverage_status']='MEASUREMENT_BLOCKED_CONTROL'; row['coverage_error']='Case reference coverage control failed'
                    else:
                        try:
                            row.update(measure_coverage(cov,iso,info,cp,c,src,'GeneratedLoopTest',root/'coverage'/t,prior)); row['coverage_status']='MEASURED'
                        except Exception as exc:row['coverage_status']='MEASUREMENT_BLOCKED'; row['coverage_error']=str(exc)
                    if c in PRIMARY:
                        if not loop_ok[c]:row['loop_status']='MEASUREMENT_BLOCKED_CONTROL'; row['loop_error']='Case reference loop control failed'
                        else:
                            try:
                                obs=run_loop(iso,info,cp,c,protocol['cases'][c]['package'],src,'GeneratedLoopTest',root/'loop'/t,overlays[c],prior)
                                row.update(loop_metrics(obs)); row['loop_status']='MEASURED'
                            except Exception as exc:row['loop_status']='MEASUREMENT_BLOCKED'; row['loop_error']=str(exc)
                    print(t,c,'LINE',row['line_percent'],'BRANCH',row['branch_percent'],'LOOP',row['loop_percent'],row['coverage_status'],row['loop_status'],row['coverage_error'],row['loop_error'],flush=True)
                out.append(row); csvout(root/'measurements.csv',out,list(row))
        require(len(out)==144,'Measurement rows incomplete')
        summary={'planned':144,'coverage_eligible':44,'primary_loop_eligible':41,
             'coverage_status_counts':dict(collections.Counter(r['coverage_status'] for r in out)),
             'loop_status_counts':dict(collections.Counter(r['loop_status'] for r in out)),
             'coverage_cases_with_validated_controls':cov_ok,'loop_cases_with_validated_controls':loop_ok,
             'confirmed_differential_trials':['R134'],'limitations':'Coverage conditional on executable fixed-version results, with paired and full planned-denominator results to be analyzed separately. Supplementary cases have no asserted loop-bin denominator. No model generation or repair.'}
        dump(root/'summary.json',summary); print('PHASE20_MEASUREMENT_SUMMARY:',json.dumps(summary,indent=2),flush=True)
    finally: evaluator.seal(root)


def selftest():
    assert loop_metrics([])['not_reached'] and loop_metrics([])['loop_percent']==0
    assert loop_metrics([0])['not_reached'] is False and loop_metrics([0])['loop_percent']==100/3
    assert loop_metrics([0,1,3,10])['loop_percent']==100 and loop_metrics([0,1,3,10])['multiple_encounters']==2
    assert len(TARGETS)==8 and len(PRIMARY)==4
    print('SELFTEST_OK: zero vs bypass, multiple-bin aggregation, eight focal descriptors. No Java or LLM executed.')


if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__); g=p.add_mutually_exclusive_group(required=True); g.add_argument('--selftest',action='store_true'); g.add_argument('--measure',action='store_true')
    a=p.parse_args(); selftest() if a.selftest else measure()
