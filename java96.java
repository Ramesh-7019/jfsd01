import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class java96 {
    public static void main(String[] args) {
        List<String> l = Arrays.asList("Ramesh", "suhas", "raghu", "Raju", "Shivaji", "Sunil");
        Stream<String> s1 = l.stream();
        s1.filter(s -> s.startsWith("R") || s.startsWith("S")).map(String::toUpperCase).forEach(System.out::println);

    }

}
