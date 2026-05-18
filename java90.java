import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class java90 {
    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4);

        Stream<Integer> s = l.stream().map(

            new Function<Integer, Integer>() {

                @Override
                public Integer apply(Integer i) {
                    return i * 2;
                }

            }

        );

        s.forEach(System.out::println);
    }
}