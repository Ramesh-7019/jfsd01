class outer{
    class inner{
        void demo(){
            System.out.println("This is inner class");
        }
    }
}
public class inner1 {
    public static void main(String[] args) {
        outer o = new outer();
        outer.inner i = o.new inner();
        i.demo();
    }
}
