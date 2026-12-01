
# Video Game Sales — Sorting Algorithm Comparison

**CPS 3440 | Analysis of Algorithms | Fall 2026**

For this project, we compare **Insertion Sort, Heap Sort, and Bucket Sort** using video game sales data. We sort games from highest to lowest global sales and study how the algorithms perform when the number of records increases.

## Project Links

- [Project Website](https://thamyrx.github.io/CPS3440-Project/)
- [GitHub Repository](https://github.com/Thamyrx/CPS3440-Project)
- [Technical Paper](https://docs.google.com/document/d/1k1unTnc7_C8-izOH7smAMdnRL6yeVNHqb5vJjyCIwc0/edit?tab=t.0)
- [Presentation](https://kean0-my.sharepoint.com/:p:/g/personal/sanchezales_kean_edu/IQDkn4p2b89pRZNX-5xj58FeATGMIIOFww7TJ8L9PxTMYlQ?e=a0Utbu)

## Project Website

![Project Website](figures/website_preview.png)

Our website shows the algorithms, complexity analysis, benchmark results, and an interactive sorting demo.

## Problem Statement

Our goal is to find out which sorting algorithm works better when we use a large number of video game records.

We sort the games by global sales, starting with the games that sold the most copies.

Since the dataset was already ranked, we shuffled the records before running our benchmarks.

## Dataset

We use the Video Game Sales dataset by Gregory Smith from Kaggle. Our group added 40 more games to the original dataset.

- Total records: 16,640
- Total columns: 11
- Sorting field: Global_Sales
- Sales unit: Millions of copies
- Sorting order: Highest to lowest

[Original Kaggle Dataset](https://www.kaggle.com/datasets/gregorut/videogamesales)

[Updated Dataset](data/vgsalesUpdated.csv)

## Algorithms

### Insertion Sort — Java

Insertion Sort moves each game into its correct position. It works well with small datasets but becomes slower when the number of records increases.

### Heap Sort — Java

Heap Sort uses a Min Heap to organize the games and sort them from highest to lowest global sales.

### Bucket Sort — Python

We implemented two versions of Bucket Sort:

- Standard Bucket Sort: Divides the sales values into buckets and uses Insertion Sort inside each bucket.
- Log-adaptive Bucket Sort: Uses a logarithmic transformation to distribute the sales values and Python's built-in sort inside each bucket.

Both Python functions return the sales values in ascending order. We reverse the output to match our descending ranking.

## Time Complexity

| Algorithm | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Heap Sort | O(n)* | O(n log n) | O(n log n) | O(1) |
| Standard Bucket Sort | O(n + k) | O(n + k)** | O(n² + k) | O(n + k) |
| Log-adaptive Bucket Sort | O(n + k) | O(n + k)** | O(n log n + k) | O(n + k) |

n = Number of records.

k = Number of buckets, which defaults to n.

*Our Heap Sort implementation can run in linear time when all values are equal.

**Bucket Sort can achieve expected linear time when the values are distributed evenly across the buckets.

## Benchmark Results

We tested the algorithms using four different input sizes:

- 100 records
- 1,000 records
- 10,000 records
- 16,640 records

Each input size was tested five times using the same seeded shuffled samples.

### Average Execution Time (Milliseconds)

| Algorithm | 100 | 1,000 | 10,000 | 16,640 |
|---|---:|---:|---:|---:|
| Insertion Sort | 0.187 | 2.485 | 51.156 | 152.383 |
| Heap Sort | 0.019 | 0.151 | 1.515 | 2.715 |
| Standard Bucket Sort | 0.050 | 0.775 | 3.358 | 5.816 |
| Log-adaptive Bucket Sort | 0.044 | 0.334 | 3.042 | 14.830 |

![Runtime Comparison](figures/runtime_comparison.png)

### Average Comparisons

| Records | Insertion Sort | Heap Sort |
|---:|---:|---:|
| 100 | 2,559.4 | 1,030.0 |
| 1,000 | 247,724.6 | 16,822.2 |
| 10,000 | 24,499,426.6 | 235,264.8 |
| 16,640 | 67,981,725.6 | 414,743.6 |

![Comparison Graph](figures/comparisons_comparison.png)

### Average Shifts and Swaps

| Records | Insertion Sort Shifts | Heap Sort Swaps |
|---:|---:|---:|
| 100 | 2,464.6 | 581.2 |
| 1,000 | 246,732.6 | 9,045.8 |
| 10,000 | 24,489,437.4 | 124,073.2 |
| 16,640 | 67,965,097.2 | 217,992.2 |

The Python Bucket Sort implementations do not count comparisons or swaps, so those measurements are not included.

### Results Analysis

Heap Sort had the lowest average execution time with the full dataset in our verification run.

Both Bucket Sort versions also performed better than Insertion Sort at the full dataset size.

One unusually slow log-adaptive Bucket Sort trial increased its average execution time.

The measurements were collected locally using OpenJDK 21 and Python 3.13 on Linux. Java sorts full game records, while Python sorts numeric sales values. Heap Sort and the Python algorithms used three warm-up runs, while Insertion Sort did not. These differences can affect the comparison.

[Complete Benchmark Results](results/algorithm_comparison.csv)

[Python Benchmark Trials](results/bucket_sort_trials.csv)

## Technologies Used

- Java
- Python
- Pandas
- HTML
- CSS
- JavaScript
- Visual Studio Code
- GitHub
- GitHub Pages
- PowerShell

## Installation

Make sure Java JDK, Python, and Git are installed.

Clone the repository:

```powershell
git clone https://github.com/Thamyrx/CPS3440-Project.git
cd CPS3440-Project
```

Install the Python requirements:

```powershell
python -m pip install -r requirements.txt
```

## How to Run

### Compile Java

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -encoding UTF-8 -d out src/DatabaseController.java src/VideoGameSales.java src/vgsalesMainTester.java src/HeapSortGames.java tests/SortingTests.java
```

### Insertion Sort

```powershell
java -cp out vgsalesMainTester
```

### Heap Sort

```powershell
java -cp out HeapSortGames
```

### Bucket Sort

```powershell
python src/run_bucket_sort.py
```

The Python runner executes both versions of Bucket Sort.

## Testing

We tested the algorithms using different situations, including:

- Empty arrays
- Single values
- Duplicate sales values
- Descending sorting order
- Full dataset loading

Run the Java tests:

```powershell
java -cp out SortingTests
```

Run the Python tests:

```powershell
python tests/test_bucket_sort.py
```

[Saved Test Results](results/comparison_tests.txt)

## Benchmarks

To run the complete benchmark comparison:

```powershell
python benchmarks/run_comparison.py
```

The script runs the Java and Python programs and saves the measurements in the results folder.

The website graphs show the saved verification results and do not automatically change after a new benchmark run.

## Repository Structure

```text
CPS3440-Project/
├── README.md
├── CONTRIBUTIONS.md
├── LICENSE
├── .gitignore
├── index.html
├── requirements.txt
├── src/
├── data/
├── tests/
├── benchmarks/
├── results/
├── figures/
├── docs/
└── presentation/
```

## Team Members

| Member | Contribution |
|---|---|
| Alessandro Sanchez | Heap Sort, GitHub repository and website |
| Andy Espinosa | Benchmarking, technical paper and presentation |
| Makayla Hall | Python Bucket Sort |
| Gianni Rivera | Contribution to be confirmed |

[Individual Contributions](CONTRIBUTIONS.md)

## Conclusion

This project helped us understand how different sorting algorithms perform using a real dataset.

Insertion Sort was simple to implement, but its execution time increased with larger input sizes. Heap Sort and Bucket Sort showed better performance at the full dataset size in our verification run.

We also learned how to test algorithms, compare their performance, and present our results using a GitHub website.

The measurements in this README are local verification results. Our team should confirm the final benchmark results and make sure the paper and presentation match them.
