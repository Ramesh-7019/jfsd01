interface parent{
    void parentdemo(String color);
}
interface child extends parent{
    void childdemo(float age);
}
class grandchild implements child{
    public void parentdemo(String color){
        System.out.println("Color: " + color);
    }
    public void childdemo(float age){
        System.out.println("Age: " + age);
    }
}
public class interface3 {
    public static void main(String[] args) {
        grandchild obj = new grandchild();
        obj.parentdemo("Red");
        obj.childdemo(30.5f);
    }

    
}
