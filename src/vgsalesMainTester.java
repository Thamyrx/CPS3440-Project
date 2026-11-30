import java.util.Collections;
import java.util.List;

public class vgsalesMainTester {

    public static void main(String[] args) {

        DatabaseController db = new DatabaseController();
        db.loadFromCSV("vgsalesUpdated.csv");

        List<VideoGameSales> list = db.getRecords();
        Collections.shuffle(list);

        VideoGameSales[] array1 = list.toArray(new VideoGameSales[0]);
        int num_swaps = 0;
        int num_comparisons = 0;

        /// Timer starts
        long start = System.nanoTime();
        

        /// Insertion sort loop
        for (int i = 1; i < 10001; i++) {
            VideoGameSales key = array1[i];

            
            
            int j = i - 1;
            while (j >= 0){
                num_comparisons++;
                if (array1[j].getGlobal_Sales() < key.getGlobal_Sales()) {
                array1[j + 1] = array1[j];
                j--;
                num_swaps++;
            } else {break;}
            array1[j + 1] = key;
        }
                        }

        /// Timer-ends
        long end = System.nanoTime();

        double ms_time = ((end - start) / 1000000);

        /// conversion of nanoseconds to miliseconds
        System.out.printf("Time: %.4f ms%n", ms_time);
        System.out.println();
        System.out.println("------------------Start of listing by global sales-------------------");
        System.out.println();


        /// Prints value of sales to the right
        for (int i = 0; i < array1.length; i++) {
        System.out.println(array1[i].getVGname() + " - " + array1[i].getGlobal_Sales());
        }

                System.out.printf("Time: %.4f ms%n", ms_time);
                System.out.println("Number of swaps: " +num_swaps);
                System.out.println("Number of comparisons: " + num_comparisons);
                System.out.println("Number of false comparisons: " + (num_comparisons - num_swaps));                
    }
}