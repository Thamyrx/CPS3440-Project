# Java sorting tests

`SortingTests.java` checks the Java Insertion Sort and Heap Sort algorithms with sample game records. It checks descending order, repeated sales values, empty arrays, single-record arrays, and that the CSV loads 16,640 records with the expected decimal conversion.

From the **repository root** (after uploading the Java files to `src/` and CSV to `data/`):

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -encoding UTF-8 -d out src/DatabaseController.java src/VideoGameSales.java src/vgsalesMainTester.java src/HeapSortGames.java tests/SortingTests.java
java -cp out SortingTests
```

Expected output when tests pass:

```
All tests passed: sorting, edge cases, and CSV loading.
```

Bucket Sort is written in Python. Add separate Python tests when its source file becomes available; these Java tests do **not** test Bucket Sort.
