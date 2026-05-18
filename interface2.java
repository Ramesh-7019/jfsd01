interface a2{
    default void demo1(String name,int age){
        System.out.println("Name: "+name+", Age: "+age);
    }
    static void dog(String color){
        System.out.println("Dog color: " + color);
    }
}
class b2 implements a2{
    public void demo1(String name,int age){
        System.out.println("Name: "+name+", Age: "+age);
    }
}
public class interface2 {
    public static void main(String[] args) {
        b2 obj = new b2();
        obj.demo1("John", 25);
        a2.dog("Brown");
         // This will call the default method in the interface    
    }
}
