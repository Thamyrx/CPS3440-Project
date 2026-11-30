import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Random;

// Algorithm B: Heap Sort
public class HeapSortGames {

    private static long comparisons;
    private static long swaps;

    static class Game {
        String[] fields;
        double globalSales;

        Game(String[] fields, int salesColumn) {
            this.fields = fields;

            // Accept decimal commas such as "50,29".
            this.globalSales = Double.parseDouble(
                    fields[salesColumn].trim().replace(',', '.')
            );
        }
    }

    public static void main(String[] args) throws IOException {
        String filename = "vgsalesUpdated.csv";

        List<Game> records = loadGames(filename);

        if (records.isEmpty()) {
            throw new IOException("The dataset contains no game records.");
        }

        System.out.println("Records loaded: " + records.size());

        // Give Java a few practice runs before measuring.
        for (int trial = 0; trial < 3; trial++) {
            Game[] practice = shuffledCopy(
                    records, records.size(), trial
            );
            heapSort(practice);
        }

        int[] inputSizes = {100, 1000, 10000};
        int trials = 5;

        System.out.println("\nHeap sort benchmark");
        System.out.println("Average of " + trials + " trials per size");

        System.out.printf(
                "%-10s %-15s %-18s %-15s%n",
                "Records",
                "Average ms",
                "Avg comparisons",
                "Avg swaps"
        );

        for (int size : inputSizes) {
            if (size > records.size()) {
                System.out.println(
                        "Skipping " + size + ": not enough records."
                );
                continue;
            }

            double totalMilliseconds = 0;
            long totalComparisons = 0;
            long totalSwaps = 0;

            for (int trial = 0; trial < trials; trial++) {
                // Preparation happens before timing starts.
                Game[] games = shuffledCopy(
                        records, size, 42 + trial
                );

                long start = System.nanoTime();
                heapSort(games);
                long finish = System.nanoTime();

                // Validation happens after timing ends.
                if (!isSorted(games)) {
                    throw new IllegalStateException("Sorting failed.");
                }

                totalMilliseconds +=
                        (finish - start) / 1_000_000.0;

                totalComparisons += comparisons;
                totalSwaps += swaps;
            }

            System.out.printf(
                    Locale.US,
                    "%-10d %-15.6f %-18.1f %-15.1f%n",
                    size,
                    totalMilliseconds / trials,
                    (double) totalComparisons / trials,
                    (double) totalSwaps / trials
            );
        }

        // Sort the entire dataset for the final display.
        Game[] allGames = shuffledCopy(
                records, records.size(), 42
        );

        heapSort(allGames);

        if (!isSorted(allGames)) {
            throw new IllegalStateException(
                    "Full dataset sorting failed."
            );
        }

        System.out.println("\nTop 10 records by global sales");

        System.out.printf(
                "%-5s %-45s %-10s %s%n",
                "No.",
                "Game",
                "Platform",
                "Global Sales"
        );

        for (int i = 0; i < Math.min(10, allGames.length); i++) {
            Game game = allGames[i];

            System.out.printf(
                    Locale.US,
                    "%-5d %-45s %-10s %.2f%n",
                    i + 1,
                    game.fields[1],
                    game.fields[2],
                    game.globalSales
            );
        }

        System.out.println("\nAll sorting checks passed.");
    }

    // Select a reproducible random sample from the full dataset.
    private static Game[] shuffledCopy(
            List<Game> records, int size, long seed) {

        List<Game> copy = new ArrayList<>(records);
        Collections.shuffle(copy, new Random(seed));

        return copy.subList(0, size).toArray(new Game[0]);
    }

    public static void heapSort(Game[] games) {
        comparisons = 0;
        swaps = 0;

        int size = games.length;

        // Build a min-heap.
        for (int i = size / 2 - 1; i >= 0; i--) {
            heapify(games, size, i);
        }

        // Move the smallest remaining record to the end.
        // The final order is highest to lowest.
        for (int end = size - 1; end > 0; end--) {
            swap(games, 0, end);
            heapify(games, end, 0);
        }
    }

    private static void heapify(
            Game[] games, int size, int root) {

        while (true) {
            int smallest = root;
            int left = 2 * root + 1;
            int right = 2 * root + 2;

            if (left < size) {
                comparisons++;

                if (games[left].globalSales
                        < games[smallest].globalSales) {
                    smallest = left;
                }
            }

            if (right < size) {
                comparisons++;

                if (games[right].globalSales
                        < games[smallest].globalSales) {
                    smallest = right;
                }
            }

            if (smallest == root) {
                return;
            }

            swap(games, root, smallest);
            root = smallest;
        }
    }

    private static void swap(
            Game[] games, int first, int second) {

        Game temporary = games[first];
        games[first] = games[second];
        games[second] = temporary;

        swaps++;
    }

    private static boolean isSorted(Game[] games) {
        for (int i = 1; i < games.length; i++) {
            if (games[i - 1].globalSales < games[i].globalSales) {
                return false;
            }
        }

        return true;
    }

    private static List<Game> loadGames(String filename)
            throws IOException {

        List<Game> records = new ArrayList<>();

        // Encoding compatible with the uploaded CSV.
        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(filename),
                Charset.forName("windows-1252"))) {

            String headerLine = reader.readLine();

            if (headerLine == null) {
                throw new IOException("The CSV file is empty.");
            }

            String[] headers = parseCsvLine(headerLine);
            int salesColumn = -1;

            for (int i = 0; i < headers.length; i++) {
                if (headers[i].trim().equals("Global_Sales")) {
                    salesColumn = i;
                    break;
                }
            }

            if (salesColumn == -1) {
                throw new IOException(
                        "Global_Sales column was not found."
                );
            }

            String line;
            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] fields;

                try {
                    fields = parseCsvLine(line);
                } catch (IllegalArgumentException exception) {
                    throw new IOException(
                            "Invalid CSV format on line " + lineNumber,
                            exception
                    );
                }

                if (fields.length != headers.length) {
                    throw new IOException(
                            "Incorrect column count on line "
                                    + lineNumber
                    );
                }

                try {
                    Game game = new Game(fields, salesColumn);

                    if (!Double.isFinite(game.globalSales)
                            || game.globalSales < 0) {
                        throw new NumberFormatException(
                                "Sales must be finite and nonnegative."
                        );
                    }

                    records.add(game);

                } catch (NumberFormatException exception) {
                    throw new IOException(
                            "Invalid Global_Sales on line "
                                    + lineNumber,
                            exception
                    );
                }
            }
        }

        return records;
    }

    // Handles quoted commas and escaped quotes.
    // The supplied dataset contains one record per line.
    private static String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char character = line.charAt(i);

            if (character == '"') {
                if (insideQuotes
                        && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    field.append('"');
                    i++;

                } else {
                    insideQuotes = !insideQuotes;
                }

            } else if (character == ',' && !insideQuotes) {
                fields.add(field.toString());
                field.setLength(0);

            } else {
                field.append(character);
            }
        }

        if (insideQuotes) {
            throw new IllegalArgumentException(
                    "Unclosed quotation mark in CSV record."
            );
        }

        fields.add(field.toString());

        return fields.toArray(new String[0]);
    }
}