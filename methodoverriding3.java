class mobile{
    int RAM;
    int ROM;
    public void parentmobiledetails(int RAM, int ROM){
        this.RAM = RAM;
        this.ROM = ROM; 
        System.out.println("RAM: "+RAM+"GB");
        System.out.println("ROM: "+ROM+"GB");
    }
}
class samsung extends mobile{
    int price;
    public void childmobiledetails1(int RAM, int ROM, int price){
        super.parentmobiledetails(RAM, ROM);
        this.price = price;
        System.out.println("Price: $"+price);
    }
}
class apple extends mobile{
    int battery;
    public void childmobiledetails2(int RAM, int ROM, int battery){
        super.parentmobiledetails(RAM, ROM);
        this.battery = battery;
        System.out.println("Battery: "+battery+"mAh");
    }
    
}
public class methodoverriding3 {
    public static void main(String[] args) {
        samsung s = new samsung();
        apple a = new apple();
        
        System.out.println("child1 mobile details:");
        s.childmobiledetails1(8, 128, 999);
        
        System.out.println("\nchild2 Mobile Details:");
        a.childmobiledetails2(6, 64, 3000);
        
    }
    
}
