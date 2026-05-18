class abcd{
    public void add(int a,int b){
        System.out.println("the sum is "+(a+b));
    }
    public void add(int a,int b, int c){
        System.out.println("the sum is "+(a+b+c));
    }
}

public class methodoverloading {
    public static void main(String[] args) {
        abcd obj = new abcd();
        obj.add(5, 10);
        obj.add(5, 10, 15);
    }
}
