import java.util.ArrayDeque;
public class collection10 {
    public static void main(String[] args) {
        ArrayDeque<Integer> p= new ArrayDeque<>();
        p.offer(10);
        p.offer(200);
        p.offer(35);
        p.offer(50);
        System.out.println(p);
        p.poll();
        System.out.println(p);
        p.pop();
        System.out.println(p);
        p.offer(38);
        p.offer(52);
        System.out.println(p);
        p.peek();
        System.out.println(p);
        p.offerFirst(105);
        System.out.println(p);
        p.offerLast(64);
        System.out.println(p);
        p.pollFirst();
        System.out.println(p);
        p.pollLast();
        System.out.println();
        
        System.out.println(p.peekFirst());
        
        System.out.println(p.peekLast());






    }
    
}
