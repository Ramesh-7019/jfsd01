import java.util.PriorityQueue;

public class collection8 {
    public static void main(String[] args) {
        PriorityQueue<Integer> p  = new PriorityQueue<>();
        p.offer(10);
        System.out.println(p);
        p.offer(20);
        p.offer(6);
        System.out.println(p);
        p.poll();
        System.out.println(p);
        System.out.println(p.size());
        p.peek();
        System.out.println(p);
        p.remove();
        System.out.println(p);
        p.offer(200);
        p.offer(65);
        System.out.println(p);
        System.out.println(p.isEmpty());
        System.out.println(p.getClass());
        System.out.println(p.contains(5));
        System.out.println(p.equals());

        
    }
    
}
