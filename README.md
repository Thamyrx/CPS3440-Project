
# Video Game Sales — Sorting Algorithm Comparison

**CPS 3440 | Analysis of Algorithms | Fall 2026**

## About Our Project

For this project, we compare three sorting algorithms: Insertion Sort, Heap Sort, and Bucket Sort.

We use a video game sales dataset with 16,640 records. Our goal is to sort the games from highest to lowest global sales and see how each algorithm performs when we increase the number of games.

## Project Links

- **Website:** https://thamyrx.github.io/CPS3440-Project/
- **GitHub Repository:** https://github.com/Thamyrx/CPS3440-Project
- **Technical Paper:** [Google Docs](https://docs.google.com/document/d/1k1unTnc7_C8-izOH7smAMdnRL6yeVNHqb5vJjyCIwc0/edit?tab=t.0)
- **Presentation:** [PowerPoint](https://kean0-my.sharepoint.com/:p:/g/personal/sanchezales_kean_edu/IQDkn4p2b89pRZNX-5xj58FeATGMIIOFww7TJ8L9PxTMYlQ?e=a0Utbu)

## Project Website

![Project Website](figures/website_preview.png)

Our website shows the sorting algorithms, time complexity, benchmark results, graphs, and a sorting demo.

## The Problem

We wanted to find out which sorting algorithm performs better when working with a large number of video games.

Our dataset was already organized by rank, so we shuffled the records before running the tests.

We tested different input sizes to compare the execution time and the number of comparisons made by each algorithm.

## Dataset

We used the Video Game Sales dataset by Gregory Smith from Kaggle.

Our group added 40 more games to the original dataset, giving us a total of 16,640 records.

- **Dataset:** Video Game Sales
- **Source:** https://www.kaggle.com/datasets/gregorut/videogamesales
- **Total Records:** 16,640
- **File:** `data/vgsalesUpdated.csv`
- **Sorting Column:** `Global_Sales`
- **Sorting Order:** Highest to lowest sales

Global sales are measured in millions of copies sold.

## Sorting Algorithms

### 1. Insertion Sort (Java)

Insertion Sort compares each game with the previous games and moves it into the correct position.

This algorithm is simple, but it becomes slower when we increase the number of records.

**Source Code:** [vgsalesMainTester.java](src/vgsalesMainTester.java)

### 2. Heap Sort (Java)

Heap Sort uses a Min Heap to organize the records. It moves the smallest sales value to the end and repeats until all the games are sorted.

We expected Heap Sort to work better with larger datasets because of its time complexity.

**Source Code:** [HeapSortGames.java](src/HeapSortGames.java)

### 3. Bucket Sort (Python)

Bucket Sort is our third algorithm, written in Python.

It places values into different buckets before sorting them. We will add the full implementation details when the Python code is confirmed.

## Time Complexity

| Algorithm | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) |
| Bucket Sort | To confirm | To confirm | To confirm | To confirm |

Insertion Sort works better when the dataset is small or almost sorted.

Heap Sort has better performance for larger datasets because its average and worst-case time complexity is O(n log n).

Our Heap Sort uses an iterative heapify method, so the sorting process only needs O(1) extra space. For special inputs, such as when all sales values are equal, our implementation can finish in O(n) time.

Bucket Sort's complexity will depend on its Python implementation.

## Benchmark Results

We tested Insertion Sort and Heap Sort using four input sizes:

- 100 records
- 1,000 records
- 10,000 records
- 16,640 records

Each test was repeated five times to calculate the average results.

The following numbers are from our local Java verification tests.

### Average Runtime (Milliseconds)

| Algorithm | 100 | 1,000 | 10,000 | 16,640 |
|---|---:|---:|---:|---:|
| Insertion Sort | 0.203 | 2.256 | 50.586 | 160.746 |
| Heap Sort | 0.018 | 0.106 | 1.373 | 2.545 |
| Bucket Sort | — | — | — | — |

### Runtime Comparison Graph

![Runtime Comparison](figures/runtime_comparison.png)

### Average Comparisons

| Algorithm | 100 | 1,000 | 10,000 | 16,640 |
|---|---:|---:|---:|---:|
| Insertion Sort | 2,559.4 | 247,724.6 | 24,499,426.6 | 67,981,725.6 |
| Heap Sort | 1,030 | 16,822.2 | 235,264.8 | 414,743.6 |
| Bucket Sort | — | — | — | — |

### Comparisons Graph

![Comparisons Graph](figures/comparisons_comparison.png)

### Results Summary

Before testing, we expected Heap Sort to be faster than Insertion Sort, especially with more games.

After testing the full dataset, Heap Sort took around 2.5 ms, while Insertion Sort took around 160.7 ms.

The results were what we expected, but the difference became much bigger when we increased the number of records.

These results helped us understand why choosing the right algorithm is important.

The results above are from our local Java tests. Our group's technical paper has measurements from another run, so we still need to confirm one final set of results.

Bucket Sort results will be added after testing the Python code.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Insertion Sort and Heap Sort |
| Python | Bucket Sort |
| Visual Studio Code | Programming and testing |
| HTML, CSS, JavaScript | Project website |
| GitHub | Repository and source code |
| GitHub Pages | Website hosting |
| PowerShell | Java benchmark script |

## Installation

To run this project, you need:

- Java JDK 17 or newer
- Python 3
- Visual Studio Code or another code editor

Download the repository from GitHub or clone it using:

```powershell
git clone https://github.com/Thamyrx/CPS3440-Project.git
cd CPS3440-Project
```

Make sure Java is installed:

```powershell
java -version
javac -version
```

The dataset should be located in:

`data/vgsalesUpdated.csv`

## How to Run the Programs

Open the project folder in Visual Studio Code.

All commands should be entered in the terminal from the main repository folder.

### Step 1: Compile the Java Files

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null

javac -encoding UTF-8 -d out src/DatabaseController.java src/VideoGameSales.java src/vgsalesMainTester.java src/HeapSortGames.java tests/SortingTests.java
```

### Step 2: Run Insertion Sort

```powershell
java -cp out vgsalesMainTester
```

### Step 3: Run Heap Sort

```powershell
java -cp out HeapSortGames
```

Both Java programs use the video game sales dataset.

They display the sorting results, execution time, and other measurements.

### Step 4: Run Bucket Sort

Bucket Sort uses Python. We will add its exact command after uploading the final Python file.

## Testing

We created Java tests to check if the algorithms sort the games correctly.

The tests include:

- Descending sales order
- Games with equal sales values
- Empty arrays
- Arrays with one record
- CSV data loading

To run the Java tests:

```powershell
java -cp out SortingTests
```

To run the Java benchmark script:

```powershell
.\benchmarks\run_benchmarks.ps1
```

The benchmark output is saved in the `results/` folder.

## Repository Structure

```text
CPS3440-Project/
|
|-- README.md
|-- CONTRIBUTIONS.md
|-- LICENSE
|-- .gitignore
|-- index.html
|
|-- src/
|   |-- DatabaseController.java
|   |-- VideoGameSales.java
|   |-- vgsalesMainTester.java
|   |-- HeapSortGames.java
|
|-- data/
|   |-- vgsalesUpdated.csv
|
|-- tests/
|   |-- SortingTests.java
|
|-- benchmarks/
|   |-- run_benchmarks.ps1
|
|-- results/
|   |-- Benchmark results and logs
|
|-- figures/
|   |-- website_preview.png
|   |-- runtime_comparison.png
|   |-- comparisons_comparison.png
|
|-- docs/
|   |-- Technical paper
|
|-- presentation/
|   |-- Final presentation
```

The Python Bucket Sort file will be added to the `src/` folder when available.

## Team Members and Contributions

| Team Member | Contributions |
|---|---|
| Alessandro Sanchez | GitHub repository, website development, and Heap Sort work |
| Andy Espinosa | Benchmarking, technical paper, and presentation draft |
| Makayla Hall | Bucket Sort implementation in Python |
| Gianni Rivera | Contribution details to be confirmed |

For more information, see [CONTRIBUTIONS.md](CONTRIBUTIONS.md).

## Technical Paper and Presentation

Our technical paper explains the algorithms, time complexity, benchmark methods, and results.

**Technical Paper:** [View on Google Docs](https://docs.google.com/document/d/1k1unTnc7_C8-izOH7smAMdnRL6yeVNHqb5vJjyCIwc0/edit?tab=t.0)

**Final Presentation:** [View PowerPoint](https://kean0-my.sharepoint.com/:p:/g/personal/sanchezales_kean_edu/IQDkn4p2b89pRZNX-5xj58FeATGMIIOFww7TJ8L9PxTMYlQ?e=a0Utbu)

## Future Improvements

In the future, we would like to add more sorting options, such as sorting games by genre or release year.

We also want to test the algorithms using larger datasets and improve the website with more features.

This project helped us understand how different sorting algorithms work and why their performance matters when working with real data.

