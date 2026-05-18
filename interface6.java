interface fruits{
    void apple(String color,int price);
    void mango(String varietyname,int price);
    default void apple1(String tasteofapple){
        System.out.println("taste of apple is "+tasteofapple);
    }
    static void mango1(String tasteofmango){
        System.out.println("taste of mango is "+tasteofmango);
    }
}
class market implements fruits{
    public void apple1(String tasteofapple){
        System.out.println("taste of apple is "+tasteofapple);
    }
    public void apple(String color,int price){
        System.out.println("color of apple is "+color);
        System.out.println("price of apple is "+price);
    }
    public void mango(String varietyname,int price){
        System.out.println("variety name of mango is "+varietyname);
        System.out.println("price of mango is "+price);
    }
}
public class interface6 {
    public static void main(String[] args) {
        market a=new market();
        a.apple("red",100);
        a.mango("alphonso",200);
        a.apple1("sweet");
        fruits.mango1("sweet");
    }
    
}
