import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class java871 {
    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5);

        l.forEach(new Consumer<Integer>() {

            @Override
            public void accept(Integer i) {
                System.out.println(i);
            }

        });
    }
}