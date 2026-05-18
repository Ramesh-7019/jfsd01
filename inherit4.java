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
        this.price=50000;
    }   
    public void demo3()
    {
        System.out.println("Price: " + price);
    }
}


public class inherit4 {
    public static void main(String[] args) {
        shine obj = new shine("2", "Petrol", "Red", 123452, 50000);
        obj.demo1();
        obj.demo2();
        obj.demo3();
       
    }
    
}
