"""Run the two Java programs and standard Python Bucket Sort.
Run from the repository root: python benchmarks/run_comparison.py
"""
import csv
import platform
import subprocess
import sys
import time
from pathlib import Path
from statistics import mean

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / "src"))
from bucket_sort import standard_bucket_sort
from data_loader import load_and_clean_vgsales

SIZES = (100, 1000, 10000, 16640)


def run(args):
    return subprocess.check_output(args, cwd=ROOT, text=True, encoding="utf-8", stderr=subprocess.STDOUT)


def main():
    out = ROOT / "out"
    results = ROOT / "results"
    out.mkdir(exist_ok=True)
    results.mkdir(exist_ok=True)
    df = load_and_clean_vgsales(ROOT / "data/vgsalesUpdated.csv")
    values = df["Global_Sales"].tolist()
    assert len(values) == SIZES[-1]
    print("Compiling Java and running tests...", flush=True)
    files = list((ROOT / "src").glob("*.java")) + list((ROOT / "tests").glob("*.java"))
    run(["javac", "-encoding", "UTF-8", "-d", str(out), *map(str, files), str(ROOT / "benchmarks/BenchmarkSamples.java")])
    java = ["java", "-Dfile.encoding=UTF-8", "-cp", str(out)]
    test_log = run(java + ["SortingTests"]) + run([sys.executable, str(ROOT / "tests/test_bucket_sort.py")])
    (results / "comparison_tests.txt").write_text(test_log, encoding="utf-8")
    print(test_log, flush=True)
    indices = [list(map(int, line.split(","))) for line in run(java + ["BenchmarkSamples", str(len(values))]).splitlines()]
    rows = []
    for name, main_class, file, movement in (
        ("Insertion Sort", "vgsalesMainTester", "insertion_sort_comparison.txt", "shifts"),
        ("Heap Sort", "HeapSortGames", "heap_sort_comparison.txt", "swaps"),
    ):
        print(f"Running {name}...", flush=True)
        output = run(java + [main_class])
        (results / file).write_text(output, encoding="utf-8")
        count = 0
        for line in output.splitlines():
            fields = line.split()
            if len(fields) == 4 and fields[0].isdigit() and int(fields[0]) in SIZES:
                n, ms, comparisons, movements = fields
                rows.append([name, int(n), float(ms), float(comparisons), float(movements), movement])
                count += 1
        assert count == len(SIZES), f"Missing benchmark rows for {name}"
    trial_rows = []
    for name, algorithm in (("Bucket Sort", standard_bucket_sort),):
        print(f"Running {name}...", flush=True)
        for _ in range(3):
            algorithm(values)[::-1]
        for size in SIZES:
            times = []
            for trial, order in enumerate(indices, start=1):
                sample = [values[i] for i in order[:size]]
                expected = sorted(sample, reverse=True)
                start = time.perf_counter_ns()
                ranked = algorithm(sample)[::-1]
                elapsed = (time.perf_counter_ns() - start) / 1_000_000
                assert ranked == expected, f"{name} did not sort correctly"
                times.append(elapsed)
                trial_rows.append([name, size, trial, f"{elapsed:.6f}"])
            rows.append([name, size, mean(times), "", "", "not recorded"])
            print(f"  {size:>6} games: {mean(times):.3f} ms", flush=True)
    with (results / "algorithm_comparison.csv").open("w", newline="", encoding="utf-8") as f:
        writer = csv.writer(f)
        writer.writerow(["algorithm", "records", "average_runtime_ms", "average_comparisons", "average_movements", "movement_type"])
        writer.writerows([[r[0], r[1], f"{r[2]:.6f}", *r[3:]] for r in rows])
    with (results / "bucket_sort_trials.csv").open("w", newline="", encoding="utf-8") as f:
        writer = csv.writer(f)
        writer.writerow(["algorithm", "records", "trial", "runtime_ms"])
        writer.writerows(trial_rows)
    environment = f"OS: {platform.platform()}\nPython: {sys.version}\nJava: {run(['java', '-version'])}\n"
    (results / "comparison_environment.txt").write_text(environment, encoding="utf-8")
    print("Results saved in results/algorithm_comparison.csv", flush=True)
    print("All three algorithms completed successfully.", flush=True)


if __name__ == "__main__":
    main()
