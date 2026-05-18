abstract class demo{
    abstract void java();
    abstract void display();
    void display1(){
        System.out.println("This is a concrete method in an abstract class.");
    }

}
class abhi extends demo{
    public void java(){
        System.out.println("This is the implementation of the abstract method java().");
    }
    public void display(){
        System.out.println("This is the implementation of the abstract method display().");
    }
}
public class abstract1 {
    public static void main(String[] args) {
        demo obj = new abhi();
        obj.java();
        obj.display();
        obj.display1();
    }
}
