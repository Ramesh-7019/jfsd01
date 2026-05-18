class abc{
    public void add(int a,int b){
        
        System.out.println("Addition: " + (a+b));
}
    public int sub(int a,int b){
        return a-b;
    }
}







public class add1 {
    public static void main(String[] args) {
        abc obj1=new abc();
        obj1.add(4, 5);
        int r=obj1.sub(5, 4);
        System.out.println("Subtraction: " + r);
    }
    
}
