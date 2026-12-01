# Benchmarks

We compared Insertion Sort, Heap Sort, and Bucket Sort using our video game sales dataset.

## Input Sizes

- 100 records
- 1,000 records
- 10,000 records
- 16,640 records

Our local runtime experiment used five trials per input size and three warm-up runs.

## Measurements

- Execution time in milliseconds
- Number of comparisons
- Number of shifts or swaps

The runtime results come from our local benchmark. The reported operation counts come from our team paper and presentation.

## Run the Benchmark

```powershell
python benchmarks/run_comparison.py
```

Java and the Python requirements must be installed first. The new measurements are saved in the results folder.
