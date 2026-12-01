
# Video Game Sales — Sorting Algorithm Comparison

**CPS 3440 | Analysis of Algorithms | Fall 2026**

For this project, we compare Insertion Sort, Heap Sort, and Bucket Sort using video game sales data. We sort games from highest to lowest global sales and study how the algorithms perform when the number of records increases.

## Project Links

- [Project Website](https://thamyrx.github.io/CPS3440-Project/)
- [GitHub Repository](https://github.com/Thamyrx/CPS3440-Project)
- [Technical Paper](https://docs.google.com/document/d/1k1unTnc7_C8-izOH7smAMdnRL6yeVNHqb5vJjyCIwc0/edit?tab=t.0)
- [Presentation](https://kean0-my.sharepoint.com/:p:/g/personal/sanchezales_kean_edu/IQDkn4p2b89pRZNX-5xj58FeATGMIIOFww7TJ8L9PxTMYlQ?e=a0Utbu)

## Project Website

![Project Website](figures/website_preview.png)

Our website shows the algorithms, complexity analysis, benchmark results, testing, and an interactive sorting demo.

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

Standard Bucket Sort divides the sales values into different buckets and uses Insertion Sort to organize the values inside each bucket.

The Python function returns the sales values in ascending order. We reverse the result to match our descending ranking.

## Time Complexity

| Algorithm | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Heap Sort | O(n)* | O(n log n) | O(n log n) | O(1) |
| Bucket Sort | O(n + k) | O(n + k)** | O(n² + k) | O(n + k) |

- n = Number of records.
- k = Number of buckets, which defaults to n.

*Our Heap Sort implementation can run in linear time when all values are equal.*

**Bucket Sort can achieve expected linear time when values are distributed sufficiently evenly and k is proportional to n.**

## Benchmark Results

We tested the algorithms using four different input sizes:

- 100 records
- 1,000 records
- 10,000 records
- 16,640 records

Our local runtime experiment used five trials per input size, three warm-up runs, and the same seeded shuffled samples.

### Average Execution Time (Milliseconds)

| Algorithm | 100 | 1,000 | 10,000 | 16,640 |
|---|---:|---:|---:|---:|
| Insertion Sort | 0.007 | 0.436 | 50.698 | 160.396 |
| Heap Sort | 0.010 | 0.109 | 1.490 | 2.859 |
| Bucket Sort | 0.050 | 0.885 | 3.361 | 5.953 |

![Runtime Comparison](figures/runtime_comparison.png)

### Average Comparisons

| Records | Insertion Sort | Heap Sort | Bucket Sort |
|---:|---:|---:|---:|
| 100 | 2,634.4 | 1,030.0 | 1,828.6 |
| 1,000 | 245,479.8 | 16,822.2 | 168,948.9 |
| 10,000 | 24,495,927.2 | 235,264.8 | 15,844,986.9 |
| 16,640 | 67,685,298.0 | 414,743.6 | 45,005,596.0 |

![Comparison Graph](figures/comparisons_comparison.png)

### Average Shifts and Swaps

| Records | Insertion Sort Shifts | Heap Sort Swaps | Bucket Sort Reported Swaps |
|---:|---:|---:|---:|
| 100 | 2,538.2 | 581.2 | 1,739.8 |
| 1,000 | 244,486.6 | 9,045.8 | 167,980.5 |
| 10,000 | 24,485,935.2 | 124,073.2 | 15,835,074.1 |
| 16,640 | 67,668,665.8 | 217,992.2 | 44,989,096.6 |

![Shifts and Swaps Comparison](figures/Movements_comparison.png)

### Results Analysis

Insertion Sort performed well with small inputs, but its execution time increased significantly with larger datasets.

Heap Sort had the lowest average execution time with the full dataset in our local experiment.

Bucket Sort also performed better than Insertion Sort with larger inputs. Its performance depends on how the sales values are distributed among the buckets.

The runtime measurements were collected using OpenJDK 21 and Python 3.13 on Linux. Java sorts full game records, while Python sorts numeric sales values. These differences can affect the results.

The comparison and movement counts come from our team paper and presentation, which are separate from the local runtime experiment. The reported Bucket Sort operation counts still need verification.

### Result Files

- [Insertion Sort Results](results/insertion_sort_results.txt)
- [Heap Sort Results](results/heap_sort_results.txt)
- [Bucket Sort Results](results/bucket_sort_results.txt)
- [Benchmark Summary](results/benchmark_summary.csv)
- [Results Folder](results/)

## Technologies Used

- Java
- Python
- Pandas
- Matplotlib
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

The Python program runs standard Bucket Sort using the video game sales dataset.

## Testing

We tested the algorithms using different situations to make sure they work correctly.

- Empty arrays
- Single values
- Duplicate sales values
- Descending sorting order
- Full dataset loading

The Java and Python sorting tests passed in our local verification.

Run the Java tests:

```powershell
java -cp out SortingTests
```

Run the Python tests:

```powershell
python tests/test_bucket_sort.py
```

[Test Files](tests/)

## Benchmarks

To run the benchmark comparison:

```powershell
python benchmarks/run_comparison.py
```

The script runs the Java and Python programs, tests the algorithms, and saves the benchmark measurements in the results folder.

The website graphs show the saved results and do not automatically change after a new benchmark run.

[Benchmark Files](benchmarks/)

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

| Folder | Description |
|---|---|
| src/ | Java and Python sorting algorithms |
| data/ | Video game sales dataset |
| tests/ | Algorithm correctness tests |
| benchmarks/ | Benchmark programs |
| results/ | Experimental results |
| figures/ | Benchmark graphs and website screenshot |
| docs/ | Technical paper |
| presentation/ | Project presentation |

## Team Members

| Member | Contribution |
|---|---|
| Alessandro Sanchez | Heap Sort, GitHub repository and website |
| Andy Espinosa | Insertion Sort, benchmarking, technical paper and presentation |
| Makayla Hall | Python Bucket Sort |
| Gianni Rivera | Team member |

[Individual Contributions](CONTRIBUTIONS.md)

## Conclusion

This project helped us understand how different sorting algorithms perform using a real dataset.

Insertion Sort was simple to implement, but it became slower as the number of records increased. Heap Sort and Bucket Sort showed better performance with the full dataset in our local experiment.

We also learned how to test algorithms, compare their performance, and present our results using a GitHub website.

