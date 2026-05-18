class dog5{
    String Name;
    String color;
    String breed;
    int age;
    dog5(String Name, String color, String breed, int age){
        this.Name=Name;
        this.color=color;
        this.breed=breed;
        this.age=age;
    }
    public void java2(){
         System.out.println("Name: "+Name);
         System.out.println("color: "+color);
         System.out.println("breed:"+breed);
         System.out.println("age: "+age);
    }

    
}

public class pconstuctor3 {
    public static void main(String[] args) {
        dog5 pip= new dog5("TOMMY", "BLACK","PURE",8);
        pip.java2();

        
    }
    
}
