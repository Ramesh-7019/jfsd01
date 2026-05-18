import java.util.PriorityQueue;
public class collection9 {
    public static void main(String[] args) {
        PriorityQueue<String> p= new PriorityQueue<>();
        p.offer("suhas");
        p.offer("sri");
        p.offer("jhon");
        System.out.println(p);
        p.poll();
        System.out.println(p);
    }
    
}
