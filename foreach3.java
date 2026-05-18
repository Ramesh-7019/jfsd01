import java.util.Arrays;
import java.util.List;

public class foreach3 {
    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5);

        l.forEach(i -> System.out.println(i));
    }
}