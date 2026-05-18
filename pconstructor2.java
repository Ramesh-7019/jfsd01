class abc{
    String name;
    int age;
    abc(String name, int age){
        this.name=name;
        this.age=age;
    }
    public void java(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
}


public class pconstructor2 {
    public static void main(String[] args) {
        abc obj = new abc("John", 25);
        obj.java();
    }
}
