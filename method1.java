class demo{
    String name="ajay";
    public void person(){
        System.out.println("hello person");
    }
}



  

public class method1 {
    public static void main(String[] args) {
        demo obj1=new demo();
        System.out.println("Name: " + obj1.name);
        obj1.person();
    }
    
}
