#!/usr/bin/env python3
"""Reproduce the Phase 20 descriptive analysis from the three frozen archives.

Python standard library only; no Java, model inference, or test changes.
"""
import argparse
import collections
import csv
import hashlib
import io
import json
from pathlib import Path
import re
import statistics
import zipfile

ARCHIVES={
 'generation':('phase20_generate_20261216_103701_059556.zip','49fafe7d0709df4eac72af2d05ea8c42b453c4572239a48dd505e2e6e2e5e61f'),
 'evaluation':('phase20_isolated_evaluate_20261216_112511_379414.zip','19fb24efb619ad8787b8d5b56bcdda88a4cce99d5cf5cfd93a88cfc16dc3aeda'),
 'measurement':('phase20_isolated_measure_20261216_113919_844267.zip','cb3ef3afbe5a3203607d7c665ca291636477673e7d5d07b26bf143813712c371'),
}
VARIANTS=('generic','loop_aware')
PRIMARY=('Closure-131','Closure-65','Lang-42','Math-79')
SUPPLEMENTARY=('Closure-120','Compress-23','JacksonDatabind-93','Math-33')


def require(ok,message):
    if not ok:raise RuntimeError(message)


def sha(data):return hashlib.sha256(data).hexdigest()


def verified(path,expected):
    require(sha(path.read_bytes())==expected,'Archive SHA256 mismatch: '+str(path))
    z=zipfile.ZipFile(path); names=[i.filename for i in z.infolist() if not i.is_dir()]
    records=[line.split('  ',1) for line in z.read('SHA256SUMS.txt').decode('utf-8-sig').splitlines() if line]
    require(len(set(names))==len(names) and len(records)==len({n for _,n in records}) and set(names)=={n for _,n in records}|{'SHA256SUMS.txt'},'Manifest mismatch')
    for digest,n in records:require(sha(z.read(n))==digest,'Entry checksum mismatch: '+n)
    return z


def read(z,name):return list(csv.DictReader(io.StringIO(z.read(name).decode('utf-8-sig'))))


def dump(path,obj):path.write_text(json.dumps(obj,indent=2,ensure_ascii=False)+'\n',encoding='utf-8')


def csvout(path,rows):
    require(rows,'Cannot write undefined table: '+str(path))
    fields=list(dict.fromkeys(k for r in rows for k in r))
    with path.open('w',encoding='utf-8-sig',newline='') as f:
        w=csv.DictWriter(f,fieldnames=fields);w.writeheader();w.writerows(rows)


def pct(number,total):return 100*number/total if total else None


def mean(rows,field):
    v=[float(r[field]) for r in rows if r.get(field,'')!='']
    return statistics.mean(v) if v else None


def stats(rows):
    n=len(rows);compiled=sum(r['fixed_compiled']=='True' for r in rows); passed=sum(r['fixed_status']=='PASS' for r in rows)
    detected=sum(r['causal_detection_confirmed'] for r in rows)
    cn=sum(r['coverage_status']=='MEASURED' for r in rows); ln=sum(r['loop_status']=='MEASURED' for r in rows)
    full=sum(r['loop_percent']!='' and float(r['loop_percent'])==100 for r in rows)
    full_valid=sum(r['fixed_status']=='PASS' and r['loop_percent']!='' and float(r['loop_percent'])==100 for r in rows)
    eligible_loop=sum(r['stratum']=='primary' for r in rows)
    return dict(planned=n,initial_format_pass=sum(r['generation_status']=='PENDING_HUMAN_REVIEW' for r in rows),
        approved=sum(r['review_disposition']=='APPROVED_FOR_ISOLATED_EVALUATION' for r in rows),
        fixed_compiled=compiled,compile_pct_planned=pct(compiled,n),fixed_pass=passed,fixed_pass_pct_planned=pct(passed,n),
        fixed_pass_pct_compiled=pct(passed,compiled),confirmed_detection=detected,detection_pct_planned=pct(detected,n),
        detection_pct_fixed_pass=pct(detected,passed),coverage_measured=cn,loop_measured=ln,
        line_mean_measured=mean(rows,'line_percent'),branch_mean_measured=mean(rows,'branch_percent'),loop_mean_measured=mean(rows,'loop_percent'),
        full_loop_measured=full,full_loop_pct_measured=pct(full,ln),observed_full_loop_pct_primary_planned=pct(full,eligible_loop),
        fixed_pass_and_full_loop=full_valid,fixed_pass_and_full_loop_pct_primary_planned=pct(full_valid,eligible_loop))


def pair_stats(pairs,metric):
    values=[float(r[metric+'_delta_pp']) for r in pairs if r[metric+'_delta_pp']!='']
    return {'matched_measured_pairs':len(values),'mean_delta_pp':statistics.mean(values) if values else None,
            'median_delta_pp':statistics.median(values) if values else None,'positive':sum(v>1e-9 for v in values),
            'zero':sum(abs(v)<=1e-9 for v in values),'negative':sum(v<-1e-9 for v in values)}


def analysis(source_dir,out):
    z={k:verified(source_dir/name,digest) for k,(name,digest) in ARCHIVES.items()}
    g,e,m=(z[k] for k in ('generation','evaluation','measurement'))
    try:
        gen=read(g,'generation.csv');ev=read(e,'evaluation.csv');meas=read(m,'measurements.csv')
        require(len(gen)==len(ev)==len(meas)==144,'Incomplete attempt denominator')
        ids=[f'R{i:03d}' for i in range(1,145)]; require(all([r['trial'] for r in a]==ids for a in (gen,ev,meas)),'Trial ordering mismatch')
        require(json.loads(e.read('smoke_summary.json'))=={'confirmed':32,'planned':32},'Isolation controls incomplete')
        ms=json.loads(m.read('summary.json'))
        require(ms['coverage_status_counts']=={'MEASURED':44,'NOT_MEASURED_PRIOR_INELIGIBLE':100} and ms['loop_status_counts']=={'MEASURED':41,'NOT_MEASURED_SUPPLEMENTARY':72,'NOT_MEASURED_PRIOR_INELIGIBLE':31},'Measurement counts mismatch')
        require(all(r['confirmed']=='True' for r in read(m,'coverage_controls.csv')+read(m,'loop_controls.csv')),'Measurement control failed')
        causal=json.loads(m.read('causal_review.json')); require(causal['candidate']=='R134' and causal['causal_assessment']=='CONFIRMED_LOOP_RELATED_DIFFERENTIAL','Causal assessment missing')
        merged=[]; diagnostics=[]
        for a,b,c in zip(gen,ev,meas):
            for k in ('trial','case','stratum','model','variant','repeat','seed','source_sha256'):
                require(a[k]==b[k]==c[k],'Trial metadata mismatch '+a['trial'])
            for k in ('fixed_status','buggy_status','classification'):require(b[k]==c[k],'Prior result mismatch '+a['trial'])
            r=dict(b,**{k:v for k,v in c.items() if k not in b})
            r.update(extracted_test_method_count=int(a['test_count']),generation_elapsed_seconds=float(a['elapsed_seconds']),causal_detection_confirmed=(a['trial']=='R134'))
            if r['fixed_status']=='COMPILE_FAILED':
                log=e.read(r['trial']+'/f/generated_compile.log').decode('utf-8',errors='replace'); error=re.search(r'error:\s*([^\n]+)',log)
                diagnostics.append(dict(trial=r['trial'],case=r['case'],model=r['model'],variant=r['variant'],first_diagnostic=error[1].strip() if error else 'NO_DIAGNOSTIC'))
            merged.append(r)
        require(sum(r['causal_detection_confirmed'] for r in merged)==1 and sum(r['fixed_status']=='PASS' for r in merged)==6,'Outcome counts differ')
        strata=[]; model_table=[]; cases=[]
        for s in ('all','primary','supplementary'):
            subset=[r for r in merged if s=='all' or r['stratum']==s]
            for v in ('both',)+VARIANTS:
                g1=[r for r in subset if v=='both' or r['variant']==v]; strata.append(dict(stratum=s,variant=v,**stats(g1)))
                if v!='both':
                    for model in sorted({r['model'] for r in g1}):model_table.append(dict(stratum=s,variant=v,model=model,**stats([r for r in g1 if r['model']==model])))
        for c in PRIMARY+SUPPLEMENTARY:
            for v in VARIANTS:cases.append(dict(case=c,variant=v,**stats([r for r in merged if r['case']==c and r['variant']==v])))
        index=collections.defaultdict(dict)
        for r in merged:
            if r['stratum']=='primary':index[(r['case'],r['model'],r['repeat'],r['seed'])][r['variant']]=r
        require(len(index)==36 and all(set(q)==set(VARIANTS) for q in index.values()),'Primary paired design mismatch')
        pairs=[]
        for key,v in sorted(index.items()):
            a,b=v['generic'],v['loop_aware']; am=a['loop_status']=='MEASURED';bm=b['loop_status']=='MEASURED'
            row=dict(zip(('case','model','repeat','seed'),key));row.update(generic_trial=a['trial'],loop_aware_trial=b['trial'],generic_measured=am,loop_aware_measured=bm,
                pair_availability='both' if am and bm else 'generic_only' if am else 'loop_aware_only' if bm else 'neither')
            for metric in ('line','branch','loop'):
                field=metric+'_percent';row['generic_'+field]=a[field];row['loop_aware_'+field]=b[field]
                row[metric+'_delta_pp']=float(b[field])-float(a[field]) if am and bm else ''
            pairs.append(row)
        paired=[dict(group='overall',key='all_primary',metric=k,**pair_stats(pairs,k)) for k in ('line','branch','loop')]
        for model in sorted({r['model'] for r in pairs}):paired.append(dict(group='model',key=model,metric='loop',**pair_stats([r for r in pairs if r['model']==model],'loop')))
        for c in PRIMARY:paired.append(dict(group='case',key=c,metric='loop',**pair_stats([r for r in pairs if r['case']==c],'loop')))
        summary={'archive_sha256':{k:h for k,(_,h) in ARCHIVES.items()},'planned':144,'generation_status_counts':dict(collections.Counter(r['generation_status'] for r in merged)),
            'fixed_status_counts':dict(collections.Counter(r['fixed_status'] for r in merged)),
            'review_dispositions':dict(collections.Counter(r['review_disposition'] for r in merged)),
            'coverage_status_counts':ms['coverage_status_counts'],'loop_status_counts':ms['loop_status_counts'],
            'primary_pair_availability':dict(collections.Counter(r['pair_availability'] for r in pairs)),
            'test_methods_extracted_by_format_regex':sum(r['extracted_test_method_count'] for r in merged),
            'fixed_junit_test_methods_run':sum(int(r['fixed_tests'] or 0) for r in merged if r['fixed_status'] in ('PASS','FAIL')),
            'generation_elapsed_seconds_sum':sum(r['generation_elapsed_seconds'] for r in merged),
            'fixed_failures_breakdown':dict(collections.Counter('assertion_only' if int(r['fixed_failures'])>0 and int(r['fixed_errors'])==0 else 'errors_only' if int(r['fixed_failures'])==0 else 'both' for r in merged if r['fixed_status']=='FAIL')),
            'first_compile_diagnostic_counts':dict(collections.Counter(r['first_diagnostic'] for r in diagnostics)),
            'strata':strata,'paired_comparisons':paired,'causal_review':causal,
            'interpretation_limits':'Conditional coverage includes executed assertion-failing suites; unmeasured values are not zero. Full-loop reach over planned primary requests counts observed achievement only. 16 matched pairs span three primary cases; no independent population inference. No test repair, no pooling of pilots.'}
        out.mkdir(parents=True,exist_ok=True)
        csvout(out/'results_144.csv',merged);csvout(out/'stratum_variant_summary.csv',strata);csvout(out/'model_variant_summary.csv',model_table)
        csvout(out/'case_variant_summary.csv',cases);csvout(out/'primary_pairs_36.csv',pairs);csvout(out/'paired_summary.csv',paired);csvout(out/'first_compile_diagnostics_77.csv',diagnostics)
        dump(out/'analysis_summary.json',summary);dump(out/'causal_review.json',causal)
        print('ANALYSIS_OK: 144 attempts; 44 line/branch; 41 primary loop; 16 matched pairs; one confirmed differential.')
    finally:
        for f in z.values():f.close()


if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('--source-dir',type=Path,required=True);p.add_argument('--out',type=Path,required=True)
    a=p.parse_args();analysis(a.source_dir,a.out)
