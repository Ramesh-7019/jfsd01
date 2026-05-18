import java.util.Arrays;
import java.util.List;

public class reduce1 {

    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        int r = 0;

        for (Integer i : l) {

            if (i % 2 == 0) {

                int value = i * 2;

                r = r + value;
            }
        }

        System.out.println(r);
    }
}