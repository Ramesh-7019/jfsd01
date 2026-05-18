import java.util.LinkedHashSet;
public class collection13 {
    public static void main(String[] args) {
        LinkedHashSet<Integer> l= new LinkedHashSet<>();
        l.add(5);
        l.add(45);
        l.add(82);
        l.add(65);
        System.out.println(l);
        l.remove(65);
        System.out.println(l);
        System.out.println(l.isEmpty());
        System.out.println(l.size());
        l.clear();
        System.out.println(l);


        
    }
    
}
