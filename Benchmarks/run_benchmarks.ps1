# CPS 3440 - Video Game Sales Project
# Runs our Java tests and benchmarks for Insertion Sort and Heap Sort.
# Run this file from PowerShell: .\benchmarks\run_benchmarks.ps1

# Find the main project folder (one folder above benchmarks/).
$repo = Split-Path -Parent $PSScriptRoot
Set-Location $repo

Write-Host ""
Write-Host "====================================="
Write-Host "   VIDEO GAME SALES BENCHMARK"
Write-Host "====================================="
Write-Host ""

# Make sure Java is available.
if (-not (Get-Command javac -ErrorAction SilentlyContinue) -or
    -not (Get-Command java -ErrorAction SilentlyContinue)) {
    Write-Host "Java was not found. Please install a JDK and reopen VS Code."
    exit 1
}

# Create folders for compiled files and results.
New-Item -ItemType Directory -Force -Path out, results | Out-Null

# Step 1: Compile the Java source code and tests.
Write-Host "Step 1: Compiling our Java files..."
$javaFiles = @(Get-ChildItem -Path src -Filter *.java | ForEach-Object { $_.FullName })
$testFiles = @(Get-ChildItem -Path tests -Filter *.java | ForEach-Object { $_.FullName })

if ($javaFiles.Count -eq 0 -or $testFiles.Count -eq 0) {
    Write-Host "Java source files or tests are missing. Check src/ and tests/."
    exit 1
}

& javac -encoding UTF-8 -d out @javaFiles @testFiles
if ($LASTEXITCODE -ne 0) {
    Write-Host "Compilation failed. Check the Java error shown above."
    exit 1
}
Write-Host "Compilation finished!"
Write-Host ""

# Step 2: Check if the algorithms sort correctly.
Write-Host "Step 2: Running the sorting tests..."
& java -cp out SortingTests
if ($LASTEXITCODE -ne 0) {
    Write-Host "Tests failed. Please check your Java code."
    exit 1
}
Write-Host ""

# Step 3: Run Insertion Sort and save the output.
Write-Host "Step 3: Running Insertion Sort..."
& java -cp out vgsalesMainTester > results/insertion_sort_latest.txt 2>&1
if ($LASTEXITCODE -ne 0) {
    Write-Host "Insertion Sort failed. Check results/insertion_sort_latest.txt."
    exit 1
}
Write-Host "Insertion Sort finished. Here is the end of its output:"
Get-Content results/insertion_sort_latest.txt -Tail 8
Write-Host ""

# Step 4: Run Heap Sort and save the output.
Write-Host "Step 4: Running Heap Sort..."
& java -cp out HeapSortGames > results/heap_sort_latest.txt 2>&1
if ($LASTEXITCODE -ne 0) {
    Write-Host "Heap Sort failed. Check results/heap_sort_latest.txt."
    exit 1
}
Write-Host "Heap Sort finished. Here is its benchmark summary:"
Get-Content results/heap_sort_latest.txt -TotalCount 20
Write-Host ""

Write-Host "====================================="
Write-Host "       BENCHMARK COMPLETED!"
Write-Host "====================================="
Write-Host "Saved in results/:"
Write-Host "- insertion_sort_latest.txt"
Write-Host "- heap_sort_latest.txt"
Write-Host "Timing may be different on another computer."
