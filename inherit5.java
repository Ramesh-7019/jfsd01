class a{
    public void java1(){
        System.out.println(" PARENT CLASS");
    }
}
class b extends a{
    public void java2(){
        System.out.println(" CHILD CLASS 1");
    }
}

class c extends a{
    public void java3(){
        System.out.println(" CHILD CLASS 2");
    }
}
public class inherit5 {
    public static void main(String[] args) {
        b obj1 = new b();
        obj1.java1();
        obj1.java2();
        c obj2 = new c();
        obj2.java1();
        obj2.java3();
    }
}
