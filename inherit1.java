class a{
    public void java(){
        System.out.println("java developers");
    }
}

class b extends a{
    public void react(){
        System.out.println("react developers");
    }
}



public class inherit1 {
    public static void main(String[] args) {
        b obj = new b();
        obj.java();
        obj.react();
    }
}
