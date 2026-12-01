# Benchmark results

The two `*_reference_run.txt` files are saved **local verification** runs for the corrected Java implementations, performed with OpenJDK 21 on Linux. They are **not** the team's final Windows measurements.

`benchmark_summary.csv` and `benchmark_summary.md` summarize these exact saved logs. The `*_latest.txt` files are generated on your own computer by `benchmarks/run_benchmarks.ps1`.

When Bucket Sort (Python) is available, add its original run log and measurements here. Do not copy Selection Sort values from the older paper draft into Bucket Sort rows.

For a fair final comparison, check that the same dataset, input sizes, trial count, sampling, hardware, and timing boundaries are used. Since Bucket Sort is Python, note that language runtime differences affect time results.
