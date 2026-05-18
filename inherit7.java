class car{
    String color;
    int price;
    car(String color, int price){
        this.color=color;
        this.price=price;
    }
    public void cardetails(){
        System.out.println("Color: "+color);
        System.out.println("Price: "+price);
    }
}
class bmw extends car{
    String model;
    bmw(String color, int price, String model){
        super(color, price);
        this.model=model;
    }
    public void bmwdetails(){
        System.out.println("Model: "+model);
    }
}
class audi extends car{
    String model;
    audi(String color, int price, String model){
        super(color, price);
        this.model=model;
    }
    public void audidetails(){
        System.out.println("Model: "+model);
    }
}

public class inherit7 {
    public static void main(String[] args) {
        bmw b = new bmw("Blue", 50000, "X5");
        b.cardetails();
        b.bmwdetails();
        audi a = new audi("Red", 40000, "A4");
        a.cardetails();
        a.audidetails();
    }
}
