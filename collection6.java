import java.util.Vector;
import java.util.List;

public class collection6 {
    public static void main(String[] args) {
        List<String> l = new Vector<>();
        l.add("10");
        l.add("20");
        System.out.println(l);
        l.add(2,"30");
        System.out.println(l);
        System.out.println(l.get(0));
        System.out.println(l.size());
        l.remove(1);
        System.out.println(l);
        l.add(0, "25");
        System.out.println(l);
        l.add(l.size(), "65");
        System.out.println(l);
        l.addFirst("ram"); 
        System.out.println(l);
        l.addLast("suhas");
        System.out.println(l);
        l.removeLast();
        System.out.println(l);
        l.removeFirst();
        System.out.println(l);
        System.out.println(l.size());
        l.set(2, "65");
        System.out.println(l);
        
    }
    
}
