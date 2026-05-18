import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

class demo2 implements Consumer<Integer> {
    @Override
    public void accept(Integer i) {
        System.out.println(i);
    }

}

public class java85 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5);
        Consumer<Integer> c = new demo2();
        l.forEach(c);

    }

}
