import java.util.Scanner;
class product{
    String name;
    double price;
    product(String name, double price){
        this.name=name;
        this.price=price;
    }
    public void productdetails(){
        System.out.println("Name: "+name);
        System.out.println("Price: "+price);
    }
}
class electronics extends product{
    electronics(String name, double price){
        super(name, price);
    }
    public void electronicsdetails(){
        System.out.println("Discount: "+price*0.1);
        }
}   
class grocery extends product{
    grocery(String name, double price){
        super(name, price);
    }
    public void grocerydetails(){
         System.out.println("Discount: "+price*0.15);
        }
}
class fashion extends product{
    fashion(String name, double price){
        super(name, price);
    }
    public void fashiondetails(){
        System.out.println("Discount: "+price*0.2);
        }
}

public class inherit9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter product price: ");
        double price = sc.nextDouble();
        electronics e = new electronics("Electronics", price);
        e.productdetails();
        e.electronicsdetails();
        grocery g = new grocery("Grocery", price);
        g.productdetails();
        g.grocerydetails();
        fashion f = new fashion("Fashion", price);
        f.productdetails();
        f.fashiondetails();
        sc.close();
    }
    
}
