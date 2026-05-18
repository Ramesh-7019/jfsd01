import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class reduce2 {

    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Stream<Integer> s1 = l.stream();

        Stream<Integer> s2 = s1.filter(

                new Predicate<Integer>() {

                    @Override
                    public boolean test(Integer i) {

                        return i % 2 == 0;
                    }
                }

        );

        Stream<Integer> s3 = s2.map(

                new Function<Integer, Integer>() {

                    @Override
                    public Integer apply(Integer i) {

                        return i * 2;
                    }
                }

        );

        int r = s3.reduce(

                0,

                new BinaryOperator<Integer>() {

                    @Override
                    public Integer apply(Integer i, Integer j) {

                        return i + j;
                    }
                }

        );

        System.out.println(r);
    }
}