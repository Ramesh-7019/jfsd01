interface Parent1 {
    void show1(); // abstract method
}

interface Parent2 {
    void show2(); // abstract method
}

// Child class implementing both interfaces
class Child implements Parent1, Parent2 {

    public void show1() {
        System.out.println("This is Parent1 method");
    }

    public void show2() {
        System.out.println("This is Parent2 method");
    }
}

public class interface4 {
    public static void main(String[] args) {
        Child obj = new Child();

        obj.show1();
        obj.show2();
    }
}