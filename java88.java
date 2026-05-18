
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

class demo2 implements Consumer<Integer> {
    @Override
    public void accept(Integer i) {
        System.out.println(i);
    }

}

public class java88 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1, 3, 8, 4, 6);
        Stream<Integer> s1 = l.stream();
        s1.forEach(new demo2());

    }

}
