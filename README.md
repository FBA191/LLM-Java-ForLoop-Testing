# Loop-aware Java unit test generation

Preliminary master's research evaluating whether explicit for-loop iteration guidance changes the validity, structural coverage and historical fault detection of LLM-generated JUnit tests.

## Experiment design

- Defects4J v3.0.0, commit `640a67c247e469d8f44b4b633d224c8cf9c9f885`.
- Eight historical cases: four primary cases with reference-confirmed iteration bins (Closure-131, Closure-65, Lang-42, Math-79) and four supplementary cases.
- Local models: Llama 3.1 8B, Qwen 2.5 7B, Qwen 2.5 Coder 7B. Exact model digests and decoding settings are in [Dataset/protocol.json](Dataset/protocol.json).
- Generic and loop-aware prompts with matched source/API context; seeds 42, 43, 44. 8 × 3 × 2 × 3 = 144 planned requests.

## Preliminary results

| Measure | Observed |
|---|---:|
| Planned requests | 144 |
| Compiled and executed on fixed revision | 44 |
| Fixed-version pass | 6 |
| Compilation failed | 77 |
| Not executed | 23 |
| Selected-loop coverage measured | 41 |
| Primary pairs jointly measurable | 16 |
| Mean paired loop-bin coverage difference | +4.17 percentage points |

Trial R134 (Lang-42, Qwen 2.5 7B, loop-aware prompt, repeat 3, seed 44) was evaluated using the same generated test source on both revisions. All nine test methods passed on the fixed revision; on the buggy revision, nine methods executed with one assertion failure and no runtime errors. The failing `testEscapeWithUnicodeChar` expected decimal character reference `&#128512;` (Unicode code point `U+1F600`), while the buggy revision returned `&#55357;&#56832;` as separate UTF-16 surrogate references. The historical source change and assertion logs provide preliminary evidence that the observed failure is associated with the selected loop defect. This remains a candidate detection pending independent technical confirmation, not a confirmed independently verified result. The exploratory sample does not establish general model superiority.

### Interpretation of R134 review labels

For R134, the labels `CONFIRMED_LOOP_RELATED_DIFFERENTIAL` and `causal_detection_confirmed=True` reflect an AI-assisted assessment of the archived source and execution logs. They do not indicate independent human verification, which remains pending. The `causal_detection_confirmed` flag is assigned to R134 in the archived analysis script; it is not derived from a completed independent review. R134 should therefore be reported as a candidate historical differential pending independent confirmation. The original data and evidence archives are retained unchanged for traceability.

## Repository contents

- `Dataset/`: frozen design, plan, model/environment identifiers and generation status.
- `Prompts/`: 16 exact case/condition prompts.
- `Generated_Tests/`: extracted Java tests from the main generation run; format failures and raw model responses are retained in the evidence archive.
- `Scripts/`: original Phase 20 generation, evaluation, measurement and analysis code.
- `Results/`: consolidated attempt-level data and descriptive summaries.
- `Coverage/`: measurement records and reference controls.
- `Validation/`: review manifest and isolated evaluation evidence tables.
- [Experiment_Evidence.zip](Experiment_Evidence.zip): original exported experiment archives, developmental pilots, scripts, review manifests and analysis packages; see its MANIFEST.csv for hashes. Extract it to inspect raw per-trial prompts/responses, compile and JUnit logs, coverage data and R134 evidence.

## Reproduction status

The original runners were executed in WSL2 Ubuntu 22.04.5, Java 11, pinned Defects4J and Ollama. They use fixed directory and archive paths specific to the original environment, including dependencies on earlier pilot files. The scripts are preserved as evidence; a clean clone has not been independently rerun. Restore archive paths and pinned dependencies described in the code before attempting execution. Inspect the generation, evaluation and measurement protocols and review generated Java before running it. The analysis data and archive hashes are intended to support independent checking without making new model requests.

No external literature PDFs or installed models are included. This repository is publicly accessible and provides the archived experiment materials for research inspection. Public access does not imply unrestricted reuse of third-party source or benchmark artifacts; consult the applicable licenses before reusing or redistributing those materials. AI tools assisted script preparation, evidence organization and drafting; human verification is pending for the candidate detection.
