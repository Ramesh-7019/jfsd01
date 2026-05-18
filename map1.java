import java.util.Arrays;
import java.util.List;

public class map1 {
    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        for (Integer i : l) {

            if (i % 2 == 0) {

                int result = i * 2;

                System.out.println(result);
            }
        }
    }
}