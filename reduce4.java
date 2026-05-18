import java.util.Arrays;

public class reduce4 {

    public static void main(String[] args) {

        int r = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .stream()
                .filter(i -> i % 2 == 0)
                .map(i -> i * 2)
                .reduce(0, (i, j) -> i + j);

        System.out.println(r);
    }
}
