interface i{
    void demo();
}


public class java83 {
    public static void main(String[] args) {
        i obj=() ->System.out.println("this is lambda feature");
        obj.demo();
    }
    
}
