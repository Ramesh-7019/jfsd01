interface i{
    void demo();
}

public class java82 {
    public static void main(String[] args) {
        i obj= new i()
        {
            public void demo(){
            System.out.println("this is anonymous class");
            }
        };
        obj.demo();
    }
    
}
