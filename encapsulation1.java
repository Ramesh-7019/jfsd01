class abc1{
    private String name="apple";
    private int price=200;
    public String getName(){
       return name;
    }
    public int getPrice(){
        return price;
    }
    public String setName(String name){
        this.name = name;
        return name;
        
    }
    public int setPrice(int price){
        this.price = price;
        return price;
        
    }
}
public class encapsulation1 {
    public static void main(String[] args) {
        abc1 obj = new abc1();
        System.out.println("Name: "+obj.getName());
        System.out.println("Price: $"+obj.getPrice());
        obj.setName("kasmir apple");
        obj.setPrice(300);
        System.out.println("\nUpdated Name: "+obj.getName());
        System.out.println("Updated Price: $"+obj.getPrice());
    
    }
}
