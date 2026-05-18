class a{
    public void demo1(){
        System.out.println("GRAND PARENT CLASS");
    }
}
class b extends a{
    public void demo2(){
        System.out.println("PARENT class and child class");
    }
}
class c extends b{
    public void demo3(){
        System.out.println("CHILD CLASS");
    }
}

public class inherit3 {
    public static void main(String[] args) {
        c obj = new c();
        obj.demo1();
        obj.demo2();
        obj.demo3();
    }
}
