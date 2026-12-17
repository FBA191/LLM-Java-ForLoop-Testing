PHASE 20: MAIN EXPERIMENT — REPRODUCIBLE ANALYSIS
16 December 2026

This package reports observed results of the frozen 144-request experiment.
It does not contain the full original evidence archives, which are retained
separately. No Java or LLM execution is required to reproduce the analysis.

FILES
Phase20_Final_Results_AR_EN.html    Bilingual printable results report.
phase20_analysis.py                Verification and analysis (Python 3 stdlib).
results_144.csv                    One merged record for each planned request.
stratum_variant_summary.csv        Overall and stratum-specific results.
model_variant_summary.csv          Results by model, prompt and stratum.
case_variant_summary.csv           Results by case and prompt.
primary_pairs_36.csv               All planned primary matched pairs.
paired_summary.csv                 Matched differences by metric, model and case.
first_compile_diagnostics_77.csv    First diagnostic for each fixed compile failure.
analysis_summary.json              Counts, metrics and provenance.
causal_review.json                 Confirmed R134 differential assessment.

REPRODUCE
1. Place the three unchanged Phase 20 ZIPs in a single directory:
   phase20_generate_20261216_103701_059556.zip
   phase20_isolated_evaluate_20261216_112511_379414.zip
   phase20_isolated_measure_20261216_113919_844267.zip
2. Extract this analysis package.
3. In the extracted directory, run (Windows example):
   python phase20_analysis.py --source-dir "C:\Users\Admin\Downloads" --out reproduced
   Or in Ubuntu/WSL:
   python3 phase20_analysis.py --source-dir /mnt/c/Users/Admin/Downloads --out reproduced
4. Compare the generated CSV and JSON files to the supplied data. The script
   verifies exact ZIP SHA-256 hashes and internal manifests before joining trials.

METRIC DEFINITIONS
The unit of the planned denominator is one generation request (test suite),
not an individual JUnit method. Compile and pass rates retain all planned
attempts, including format failures and the single reflection exclusion.
Line and branch means are conditional on eligible executed fixed-version suites.
Loop coverage measures the three validated bins (0, 1, >=2 iterations) on the
selected fixed-version loop in the four primary cases. A bypass is not a zero
iteration encounter. Missing coverage is not imputed as zero; supplementary
cases have no validated loop-bin denominator. Full-loop achievement per planned
attempt counts only observed achievement. Paired differences are loop-aware
minus generic, matched by case, model, repeat and seed, and are in percentage
points. Averages are descriptive; 16 jointly measured pairs span only three
primary cases. Coverage includes executable suites that fail assertions.
Confirmed defect detection requires fixed PASS, buggy FAIL, and causal evidence.
The R134 assessment is assistant-assisted, not independent expert certification.

EXPECTED REPRODUCTION CHECK
144 attempts; 44 measured line/branch; 41 measured primary loop; 36 planned
primary pairs, 16 jointly measured; 6 fixed passes; one confirmed differential.

The analysis does not pool development pilots with the main experiment, infer
training-set independence, assert statistical superiority or establish novelty.
