class dog2{
    String name;
    String color;
    dog2(String name, String color){
        this.name=name;
        this.color=color;
    }
    public void dogdetails(){
        System.out.println("Name: "+name);
        System.out.println("color: "+color);
    }
}

class babydog extends dog2{
    String name;
    String color;
    String breed;
    int age;
    babydog(String name, String color, String breed, int age){
        super(name,color);
        this.breed=breed;
        this.age=age;
    } 
    public void babydogdetails(){
        System.out.println("breed:"+breed);
        System.out.println("age: "+age);
    }  

}


public class inherit2 {
    public static void main(String[] args) {
        babydog obj = new babydog("TOMMY", "BLACK","PURE",8);
        obj.dogdetails();
        obj.babydogdetails();
    }
    
}
