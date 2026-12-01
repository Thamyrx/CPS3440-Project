import java.util.List;

// No extra testing library needed. Run with: java -cp out SortingTests
public class SortingTests {
    private static VideoGameSales game(String title, double globalSales) {
        return new VideoGameSales(0, title, "Test", 2026, "Test", "Test",
                0, 0, 0, 0, globalSales);
    }

    private static HeapSortGames.Game heapGame(String title, double globalSales) {
        String[] values = new String[11];
        for (int i = 0; i < values.length; i++) values[i] = "0";
        values[1] = title;
        values[10] = Double.toString(globalSales);
        return new HeapSortGames.Game(values, 10);
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void testInsertionSort() {
        VideoGameSales[] games = {
                game("A", 3.4), game("B", 82.7), game("C", 3.4),
                game("D", 0.1), game("E", 40.2)
        };
        vgsalesMainTester.insertionSort(games);
        check(vgsalesMainTester.isSorted(games), "Insertion Sort not in descending order");
        check(games[0].getVGname().equals("B"), "Wrong first game");
        check(games[2].getVGname().equals("A") &&
              games[3].getVGname().equals("C"), "Insertion Sort should keep ties stable");
        vgsalesMainTester.insertionSort(new VideoGameSales[0]);
        vgsalesMainTester.insertionSort(new VideoGameSales[]{game("Only", 1)});
    }

    private static void testHeapSort() {
        HeapSortGames.Game[] games = {
                heapGame("A", 3.4), heapGame("B", 82.7), heapGame("C", 3.4),
                heapGame("D", 0.1), heapGame("E", 40.2)
        };
        HeapSortGames.heapSort(games);
        for (int i = 1; i < games.length; i++) {
            check(games[i - 1].globalSales >= games[i].globalSales,
                    "Heap Sort not in descending order");
        }
        check(games[0].fields[1].equals("B"), "Wrong first heap result");
        HeapSortGames.heapSort(new HeapSortGames.Game[0]);
        HeapSortGames.heapSort(new HeapSortGames.Game[]{heapGame("Only", 1)});
    }

    private static void testCsvData() {
        DatabaseController db = new DatabaseController();
        db.loadFromCSV("data/vgsalesUpdated.csv");
        List<VideoGameSales> games = db.getRecords();
        check(games.size() == 16640, "Expected 16,640 data records");
        boolean found = false;
        for (VideoGameSales game : games) {
            if (game.getVGname().equals("Animal Crossing: New Horizons")) {
                check(Math.abs(game.getGlobal_Sales() - 50.29) < 0.000001,
                        "Decimal comma should parse as 50.29");
                found = true;
            }
        }
        check(found, "Missing updated Animal Crossing record");
    }

    public static void main(String[] args) {
        testInsertionSort();
        testHeapSort();
        testCsvData();
        System.out.println("All tests passed: sorting, edge cases, and CSV loading.");
    }
}
