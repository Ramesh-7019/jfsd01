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

public class inherit8 {
    public static void main(String[] args) {
        electronics e = new electronics("Laptop", 1000);
        e.productdetails();
        e.electronicsdetails();
        grocery g = new grocery("Rice", 50);
        g.productdetails();
        g.grocerydetails();
        fashion f = new fashion("Shirt", 30);
        f.productdetails();
        f.fashiondetails();
    }
    
}
