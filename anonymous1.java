abstract class a1{
    abstract void demo();
}
public class anonymous1 {
    public static void main(String[] args) {
        a1 obj = new a1(){
            void demo(){
                System.out.println("This is an anonymous class.");
            }
        };
        obj.demo();
    }
    
}
