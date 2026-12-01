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

The Problem

Our dataset was already sorted by rank, so we decided to shuffle the games before testing the algorithms.

We wanted to see how much time each algorithm takes to sort the same type of data. We also tested different input sizes to understand how their performance changes.

Dataset

We used the Video Game Sales dataset from Kaggle, originally published by Gregory Smith.

Our group added 40 more games to the original dataset, giving us a total of 16,640 records.

Dataset: Video Game Sales

Source: Kaggle

Total records: 16,640

File: data/vgsalesUpdated.csv

Sorting column: Global_Sales

The global sales values represent millions of copies sold.

Sorting Algorithms

1. Insertion Sort (Java)

Insertion Sort compares each game with the previous games and moves it into the correct position based on global sales.

It is simple to understand, but it can become slower when we have more records.

Java file: src/vgsalesMainTester.java

2. Heap Sort (Java)

Heap Sort uses a Min Heap to organize the games. It moves the smallest sales value to the end and repeats this process until the array is sorted.

We expected Heap Sort to work better with larger datasets because it has a better time complexity than Insertion Sort.

Java file: src/HeapSortGames.java

3. Bucket Sort (Python)

Bucket Sort is our third algorithm, written in Python.

It organizes values into buckets before sorting them. Its exact implementation and results will be included after reviewing the Python code.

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

O(n log n)

O(n log n)

O(n log n)

O(1)

Bucket Sort

To be confirmed

To be confirmed

To be confirmed

To be confirmed

Insertion Sort is useful when the dataset is small or almost sorted. Heap Sort has better performance for larger datasets in our tests.

Our Heap Sort uses an iterative heapify method, so it only needs O(1) extra space. For special inputs where every sales value is equal, this implementation can finish in O(n) time.

Bucket Sort's complexity depends on how the buckets are created and sorted.

Benchmark Results

We tested the Java algorithms using four input sizes: 100, 1,000, 10,000, and 16,640 records.

The preliminary Java verification results below are averages from five runs for each size.

Average Runtime (Milliseconds)

Algorithm

100

1,000

10,000

16,640

Insertion Sort

0.203

2.256

50.586

160.746

Heap Sort

0.018

0.106

1.373

2.545

Bucket Sort

—

—

—

—

Results

Before testing, we expected Heap Sort to be faster than Insertion Sort, especially with more games.

After testing, Heap Sort performed better as we increased the input size. The biggest difference was when we used the full dataset of 16,640 records.

We also measured comparisons and swaps or shifts to understand how much work each algorithm does.

The full benchmark results can be found in the results/ folder. Bucket Sort results will be added after testing.

Note: These are preliminary Java verification results. Our group's paper draft contains measurements from a different run. We will use one confirmed set of results for the final submission.

Graphs and Visualizations

We created graphs to compare how the algorithms perform with different input sizes.

The graphs are available in the figures/ folder. We will update the final comparison when Bucket Sort results are available.

Technologies Used

Technology

Purpose

Java

Insertion Sort and Heap Sort

Python

Bucket Sort

Visual Studio Code

Programming and testing

HTML, CSS, JavaScript

Project website

GitHub

Source code and repository

GitHub Pages

Website hosting

PowerShell

Running Java benchmark scripts

How to Run the Programs

Our project uses Java for Insertion Sort and Heap Sort, and Python for Bucket Sort.

Requirements

Java JDK 17 or newer

Python 3

Visual Studio Code or another Java/Python editor

Step 1: Download the Project

Download the repository from GitHub and open the main project folder in Visual Studio Code.

The CSV dataset should be located in data/vgsalesUpdated.csv.

Step 2: Compile the Java Files

Open the terminal in the main project folder and enter these commands in PowerShell:

New-Item -ItemType Directory -Force -Path out | Out-Null

javac -encoding UTF-8 -d out src/DatabaseController.java src/VideoGameSales.java src/vgsalesMainTester.java src/HeapSortGames.java

Step 3: Run Insertion Sort

java -cp out vgsalesMainTester

Step 4: Run Heap Sort

java -cp out HeapSortGames

Both programs read the dataset and sort the games from highest to lowest global sales.

Step 5: Run Java Tests

If you are using the repository's SortingTests.java file, compile and run it with:

javac -encoding UTF-8 -cp out -d out tests/SortingTests.java

java -cp out SortingTests

Step 6: Run Java Benchmarks

On Windows PowerShell:

.\benchmarks\run_benchmarks.ps1

The script runs the Java tests and benchmarks and saves the results.

Step 7: Run Bucket Sort

Bucket Sort is written in Python. Its exact command and any required libraries will be added after the Python file is available.

Note: Run these commands from the main repository folder. The Java programs must use the path data/vgsalesUpdated.csv.

Repository Structure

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
|-- benchmarks/
|-- results/
|-- figures/
|-- docs/
|-- presentation/

The Python Bucket Sort file will also be placed in the src/ folder after it is available.

Team Members

Alessandro Sanchez

Andy Espinosa

Makayla Hall

Gianni Rivera

You can find our individual work in CONTRIBUTIONS.md.

Future Improvements

In the future, we would like to add more sorting options to the website, such as sorting by genre or release year.

We also want to test the algorithms with larger datasets to see how much their performance changes.

This project helped us understand why choosing the right sorting algorithm is important when working with real data.
