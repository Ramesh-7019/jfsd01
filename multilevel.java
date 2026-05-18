class animal{
    String color;
    animal(String color){
        this.color=color;
    }
    public void animaldetails(){
        System.out.println("Animal color: "+color );
    }
}
class animal1 extends animal{
    String name;
    int age;
    animal1(String color, String name, int age){
        super(color);
        this.name=name;
        this.age=age;
    }
    public void animal1details(){
        System.out.println("Name: "+name+", Age: "+age);
    }
}
class animal2 extends animal1{
    String breed;
    animal2(String color, String name, int age, String breed){
        super(color, name, age);
        this.breed=breed;
    }
    public void animal2details(){
        System.out.println("Breed: "+breed);
    }
}
public class multilevel {
    public static void main(String[] args) {
        animal2 a2 = new animal2("Black", "Buddy", 3, "Golden Retriever");
        a2.animaldetails();
        a2.animal1details();
        a2.animal2details();
    }
}
