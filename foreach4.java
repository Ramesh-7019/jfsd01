import java.util.Arrays;
import java.util.List;

public class foreach4 {
    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5);

        l.forEach(System.out::println);
    }
}