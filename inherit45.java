import java.util.*;
class vehicle{
    String numberOfWheels;
    String fueltype;
    vehicle(String numberOfWheels, String fueltype){
        this.numberOfWheels=numberOfWheels;
        this.fueltype=fueltype;
    }
    public void demo1(){
        System.out.println("Number of Wheels: " + numberOfWheels);
        System.out.println("Fuel Type: " + fueltype);
    }
}
class bike extends vehicle{
    String color;
    int registrationNumber;
        bike(String numberOfWheels, String fueltype, String color, int registrationNumber){
            super(numberOfWheels, fueltype);
            this.color=color;
            this.registrationNumber=registrationNumber;
        }
    public void demo2(){
        System.out.println("Color: " + color);
        System.out.println("Registration Number: " + registrationNumber);
    }
}
class shine extends bike{
    int price;
    shine(String numberOfWheels, String fueltype, String color, int registrationNumber,int price)
    {
        super(numberOfWheels, fueltype,color,registrationNumber);
        this.price=price;
    }   
    public void demo3()
    {
        System.out.println("Price: " + price);
    }
}


public class inherit45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of wheels:");
        String numberOfWheels = sc.nextLine();
        System.out.println("Enter fuel type:");
        String fueltype = sc.nextLine();
        System.out.println("Enter color:");
        String color = sc.nextLine();
        System.out.println("Enter registration number:");
        int registrationNumber = sc.nextInt();
        System.out.println("Enter price:");
        int price = sc.nextInt();
        shine obj = new shine(numberOfWheels, fueltype, color, registrationNumber, price);
        obj.demo1();
        obj.demo2();
        obj.demo3();
        sc.close();
       
    }
    
}
