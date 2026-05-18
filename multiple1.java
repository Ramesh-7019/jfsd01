class abc{
    public void multiple(int a,int b){
        
        System.out.println("Multiplication: " + (a*b));
    }
    public int div(int a,int b){
        return a/b;
    }
}



public class multiple1 {
    public static void main(String[] args) {
        abc obj1=new abc();
        obj1.multiple(4, 5);
        int r=obj1.div(10, 2);
        System.out.println("Division: " + r);
    }
    
}
