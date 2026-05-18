class a3{
    void display(){
        class b{
            void show(){
                System.out.println("hello");
            }
            
        }
        b obj = new b();
            obj.show();
    }
        
}
public class methodlocal1 {
    public static void main(String[] args) {
        a3 obj1 = new a3();
        obj1.display();
    }
    
}


