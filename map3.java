import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class map3 {

    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Stream<Integer> s1 = l.stream();

        Stream<Integer> s2 = s1.filter(i -> i % 2 == 0);

        Stream<Integer> s3 = s2.map(i -> i * 2);

        s3.forEach(System.out::println);
    }
}
