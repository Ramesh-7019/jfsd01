abstract class vehicle {
    abstract void start();
}
class car extends vehicle {
    void start() {
        System.out.println("this is subclass1 ");
    }
}
class motorclass extends vehicle{
    void start(){
        System.out.println("this is subclass2");
    }
}
public class abstract5 {
    public static void main(String[] args) {
        car c = new car();
        motorclass m = new motorclass();
        c.start();
        m.start();
    }
}
