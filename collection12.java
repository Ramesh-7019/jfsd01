import java.util.TreeSet;
public class collection12 {
    public static void main(String[] args) {
        TreeSet<Integer> t= new TreeSet<>();
        t.add(25);
        t.add(87);
        t.add(6);
        t.add(64);
        t.add(41);
        System.out.println(t);
        t.remove(41);
        System.out.println(t);
        
        System.out.println(t.first());
        System.out.println(t.last());
        System.out.println(t.floor(10));
        t.add(35);
        System.out.println(t);
        System.out.println(t.higher(10));
        System.out.println(t.ceiling(10));
        System.out.println(t.lower(10));
        System.out.println(t.contains(6));
        System.out.println(t.isEmpty());
        t.clear();
        System.out.println(t);


    }
    
}
