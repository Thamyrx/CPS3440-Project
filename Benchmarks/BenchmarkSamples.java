import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

// Export the same shuffled row indices used by both Java programs.
public class BenchmarkSamples {
    public static void main(String[] args) {
        int count = Integer.parseInt(args[0]);
        for (int trial = 0; trial < 5; trial++) {
            List<Integer> indices = new ArrayList<>();
            for (int i = 0; i < count; i++) indices.add(i);
            Collections.shuffle(indices, new Random(42 + trial));
            for (int i = 0; i < count; i++) {
                if (i > 0) System.out.print(",");
                System.out.print(indices.get(i));
            }
            System.out.println();
        }
    }
}
