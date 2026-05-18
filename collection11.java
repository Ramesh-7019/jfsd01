import java.util.HashSet;
public class collection11 {
    public static void main(String[] args) {
        HashSet<Integer> h = new HashSet<>();
        h.add(10);
        h.add(25);
        h.add(225);
        h.add(98);
        h.add(84);
        h.add(335);
        h.remove(25);
        System.out.println(h);



        System.out.println(h.size());
        System.out.println(h.isEmpty());
        System.out.println(h.contains(84));
        h.clear();
        System.out.println(h);

    }
    
}
