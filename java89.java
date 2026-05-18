import java.util.Arrays;
import java.util.List;

import java.util.function.Predicate;
import java.util.stream.Stream;

class demo2 implements Predicate<Integer> {
    @Override
    public boolean test(Integer i) {
        return i % 2 == 0;
    }

}

public class java89 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1, 3, 8, 4, 6, 9, 7, 5, 2);
        Stream<Integer> s1 = l.stream();
        s1.filter(new demo2()).forEach(System.out::println);

    }
}