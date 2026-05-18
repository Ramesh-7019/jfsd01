class person {
    String name= "Ramesh";
    int age=18;
}

class dog{
    String name="charlie";
    String color="white";
    int age=2;
    
}


public class nayi {
    public static void main(String[] args) {
        person obj=new person();
        System.out.println("Name: " + obj.name + ", Age: " + obj.age);

        dog obj1=new dog();
        System.out.println("Name: " + obj1.name + ", Color: " + obj1.color + ", Age: " + obj1.age); 
    }
    
}
