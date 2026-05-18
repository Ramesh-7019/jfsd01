interface a1{
    void demo();
    void java();
}
class b1 implements a1{
    public void demo(){
        System.out.println("this is demo method");
    }
    public void java(){
        System.out.println("this is java method");
    }
}
public class interface1 {
    public static void main(String[] args) {
        a1 obj = new b1();
        obj.demo();
        obj.java();
    }
}
