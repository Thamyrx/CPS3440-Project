import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseController {


    private List<VideoGameSales> records;
    // Load CSV file
    public void loadFromCSV(String filePath) {
        String line;
        String csvSplitBy = ",";
        records = new ArrayList<>();

    

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            while ((line = br.readLine()) != null) {

                // Skip empty lines or header rows if dataset has a header
                if (line.trim().isEmpty() || line.startsWith("rank")) {
                    continue;
                }

                // Split the comma-separated values
                String[] values = line.split(csvSplitBy);

                // Cut the lines respectively to 11 variables
                int Rank = cutterIZ(values[0]);
                String VGname = values[1].trim();
                String Platform = values[2].trim();
                int Year = cutterIZ(values[3]);
                String Genre = values[4].trim();
                String Publisher = values[5].trim();
                double NA_Sales = cutterDZ(values[6]);
                double EU_Sales = cutterDZ(values[7]);
                double JP_Sales = cutterDZ(values[8]);
                double Other_Sales = cutterDZ(values[9]);
                double Global_Sales = cutterDZ(values[10]);

                // Pass just the variable to constructor
                VideoGameSales record = new VideoGameSales(Rank, VGname, Platform, Year, Genre, Publisher, NA_Sales, EU_Sales, JP_Sales, Other_Sales, Global_Sales);
                records.add(record); 
            }
        } 
        catch (IOException e) {
        System.err.println("Error reading the CSV file: " + e.getMessage()); } 
    }

    /// Double to Zero
    private double cutterDZ(String s) {
    try {
        return Double.parseDouble(s.trim());
    } catch (NumberFormatException e) {
        return 0.0;
    }
                                               }
                                               
                                               
    private int cutterIZ(String s) {
    try {
        return Integer.parseInt(s.trim());
    } catch (NumberFormatException e) {
        return 0;
    }
        }

        // Getter of list
    public List<VideoGameSales> getRecords() {
        return records;
    }
}
