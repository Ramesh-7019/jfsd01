abstract class demo{
    abstract void java(String m);
    void success(){
        System.out.println("Data updated successfully.");
    }
}
class demo1 extends demo{
    public void java(String m){
        System.out.println(m+"message sent successfully.");
    }

}
public class abstract2 {
    public static void main(String[] args) {
        demo1 d = new demo1();
        d.java("Hello, World!");
        d.success();
    }
}
