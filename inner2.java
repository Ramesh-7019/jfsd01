class outer2 {
    private class inner2 {
        void display() {
            System.out.println("This is an inner class.");
        }
    
    }
     void java2()
        {
            inner2 i = new inner2();
            i.display();
        }
}
public class inner2 {
    public static void main(String[] args) {
        outer2 o1 = new outer2();
        o1.java2();
       
    }
    
}
