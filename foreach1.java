import java.util.Arrays;
import java.util.List;

public class foreach1 {
    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5);

        for (int i : l) {
            System.out.println(i);
        }
    }
}