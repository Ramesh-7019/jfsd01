class parent{
    public void demo(String a){
        System.out.println("Parent class mobile : "+a);
    }
}


class child extends parent{
    public void demo(String a){
        System.out.println("Child class mobile : "+a);
    }
}
public class methodoverriding1 {
    public static void main(String[] args) {
        child c = new child();
        c.demo("iphone");
    }
}

