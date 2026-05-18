import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class java87 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5);
        
        Consumer<Integer> obj = new Consumer<Integer>() {
            public void accept(Integer i) {
                System.out.print(i);
            }

        };
        l.forEach(obj);

    }

}
