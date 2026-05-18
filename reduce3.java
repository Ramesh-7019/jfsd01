import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class reduce3 {

    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Stream<Integer> s1 = l.stream();

        Stream<Integer> s2 = s1.filter(i -> i % 2 == 0);

        Stream<Integer> s3 = s2.map(i -> i * 2);

        int r = s3.reduce(0, (i, j) -> i + j);

        System.out.println(r);
    }
}