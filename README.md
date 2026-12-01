Video Game Sales — Sorting Algorithm Comparison

CPS 3440 | Analysis of Algorithms | Fall 2026

About Our Project

For this project, we use a video game sales dataset to compare three sorting algorithms: Insertion Sort, Heap Sort, and Bucket Sort.

Our goal is to sort the games from highest to lowest global sales and compare how fast each algorithm works with different numbers of records.



Project Links

GitHub Pages Website: https://thamyrx.github.io/CPS3440-Project/

GitHub Repository: https://github.com/Thamyrx/CPS3440-Project

Technical Paper: https://docs.google.com/document/d/1k1unTnc7_C8-izOH7smAMdnRL6yeVNHqb5vJjyCIwc0/edit?tab=t.0

Presentation: https://kean0-my.sharepoint.com/:p:/g/personal/sanchezales_kean_edu/IQDkn4p2b89pRZNX-5xj58FeATGMIIOFww7TJ8L9PxTMYlQ?e=a0Utbu

The Problem:

Our dataset contains more than 16,000 video game records. We want to organize them by global sales, starting with the highest sales.

The dataset was already sorted by rank, so we shuffled the records before testing. This allows us to compare the algorithms using unsorted data.

We also want to understand how much slower or faster each algorithm becomes when we increase the number of games.

Dataset

We used the Video Game Sales dataset from Kaggle.

Dataset Name: Video Game Sales

Original Author: Gregory Smith

Source: https://www.kaggle.com/datasets/gregorut/videogamesales

Dataset File: data/vgsalesUpdated.csv

Total Records: 16,640

Sorting Column: Global_Sales

Our group added 40 more games to the original dataset. We use the game's name and global sales to sort the records.

Global sales are measured in millions of copies sold.

Sorting Algorithms

1. Insertion Sort (Java)

Insertion Sort compares each game with the previous games and moves it into the correct position.

This algorithm is simple, but it becomes slower when we use more records.

Source Code: src/vgsalesMainTester.java

2. Heap Sort (Java)

Heap Sort uses a Min Heap to organize the records. It places the game with the smallest sales at the root and moves it to the end of the unsorted array.

The algorithm repeats this process until all the games are sorted from highest to lowest sales.

Source Code: src/HeapSortGames.java

3. Bucket Sort (Python)

Bucket Sort is our third algorithm, implemented in Python.

Its implementation details and benchmark results will be added when the final Python code is available.

Time Complexity

Algorithm

Best Case

Average Case

Worst Case

Extra Space

Insertion Sort

O(n)

O(n²)

O(n²)

O(1)

Heap Sort

O(n log n)*

O(n log n)

O(n log n)

O(1)

Bucket Sort

Pending

Pending

Pending

Pending

Heap Sort has an O(n log n) upper bound. Our iterative implementation can take O(n) time for special inputs, such as when all sales values are equal.

Insertion Sort works well with small or nearly sorted datasets. Heap Sort has better performance when the number of records increases.

Bucket Sort's complexity will depend on how the buckets are implemented and sorted.

Benchmark Results

We tested the algorithms using four different input sizes:

100 records

1,000 records

10,000 records

16,640 records

The group's paper draft reports five runs for each input size. We measured execution time, comparisons, and data movements.

Average Runtime (Milliseconds)

Algorithm

100

1,000

10,000

16,640

Insertion Sort

0.0

5.4

92.4

261.5

Heap Sort

0.0

0.1

1.3

2.35

Bucket Sort

Pending

Pending

Pending

Pending

These numbers come from our group's paper draft. The 0.0 values were rounded and do not mean zero execution time.

Average Comparisons

Algorithm

100

1,000

10,000

16,640

Insertion Sort

2,634.4

245,479.8

24,495,927.2

67,685,298

Heap Sort

1,030

16,822.2

235,264.8

414,743.6

Bucket Sort

Pending

Pending

Pending

Pending

Average Swaps / Shifts

Algorithm

100

1,000

10,000

16,640

Insertion Sort (shifts)

2,538.2

244,486.6

24,485,935.2

67,668,665.8

Heap Sort (swaps)

581.2

9,045.8

124,073.2

217,992.2

Bucket Sort

Pending

Pending

Pending

Pending

Insertion Sort counts shifts, while Heap Sort counts swaps. These are different operations.

Results Summary

Before testing, we expected Heap Sort to perform better than Insertion Sort, especially with larger datasets.

After testing all 16,640 records, Heap Sort averaged 2.35 ms, while Insertion Sort averaged 261.5 ms.

This means Heap Sort was around 111 times faster than Insertion Sort in our tests.

The results were what we expected, but the difference became much bigger with more records.

The final results still need to be checked against the group's benchmark logs. Bucket Sort results will be added later.

Graphs and Visualizations

The following graphs are from separate local Java verification runs, not the draft tables above.





We will add the final graphs comparing all three sorting algorithms when Bucket Sort is completed.

Technologies Used

Java: Insertion Sort and Heap Sort

Python: Bucket Sort

Visual Studio Code: Programming and testing

HTML, CSS, JavaScript: Project website

GitHub: Repository and version control

GitHub Pages: Website hosting

PowerShell: Java benchmark script

How to Run the Program

Our project uses Java for Insertion Sort and Heap Sort, and Python for Bucket Sort.

Requirements

Before running the programs, install:

Java JDK 17 or newer

Python 3 for Bucket Sort

Visual Studio Code or another code editor

Download the repository and open its main folder in Visual Studio Code.

The following commands should be run from the main repository folder.

Step 1: Compile the Java Files

Open the terminal in Visual Studio Code and enter:

New-Item -ItemType Directory -Force -Path out | Out-Null

javac -encoding UTF-8 -d out src/DatabaseController.java src/VideoGameSales.java src/vgsalesMainTester.java src/HeapSortGames.java tests/SortingTests.java

Step 2: Run Insertion Sort

java -cp out vgsalesMainTester

Step 3: Run Heap Sort

java -cp out HeapSortGames

Both Java programs use data/vgsalesUpdated.csv.

They display the execution time, comparisons, swaps or shifts, and top 10 games by global sales.

Step 4: Run the Java Tests

java -cp out SortingTests

The tests check if the algorithms sort correctly, including when records have equal sales values.

Step 5: Run Java Benchmarks

For Windows PowerShell:

.\benchmarks\run_benchmarks.ps1

This script compiles the Java code, runs the tests, runs the sorting programs, and saves the output in the results/ folder.

Step 6: Run Bucket Sort (Python)

When the Python file is uploaded to src/, an example command is:

python src/bucket_sort.py

The exact command and Python requirements will be updated after reviewing the actual Bucket Sort code.

Repository Structure

CPS3440-Project/
│
├── README.md
├── CONTRIBUTIONS.md
├── LICENSE
├── .gitignore
├── index.html
│
├── src/
│   ├── DatabaseController.java
│   ├── VideoGameSales.java
│   ├── vgsalesMainTester.java
│   ├── HeapSortGames.java
│   └── bucket_sort.py (to be added)
│
├── data/
│   └── vgsalesUpdated.csv
│
├── tests/
│   └── SortingTests.java
│
├── benchmarks/
│   ├── README.md
│   └── run_benchmarks.ps1
│
├── results/
│   └── Benchmark outputs
│
├── figures/
│   ├── website_preview.png
│   ├── runtime_local_verification.png
│   └── comparisons_local_verification.png
│
├── docs/
│   └── technical-paper-draft.md
│
└── presentation/
    └── README.md

Team Members

Alessandro Sanchez

Andy Espinosa

Makayla Hall

Gianni Rivera

For individual contributions, see CONTRIBUTIONS.md.

Technical Paper and Presentation

Technical Paper: View Paper Draft

The paper still needs to be updated to replace the earlier Selection Sort sections with Bucket Sort.

Presentation: The final PowerPoint will be uploaded to the presentation/ folder.

Future Improvements

We would like to add more features to the project in the future, including sorting video games by genre, release year, and other information.

We also want to finish comparing Bucket Sort with the other two algorithms and test the programs with larger datasets.

Our main goal is to understand how choosing different sorting algorithms affects performance when working with real data.
