class Car {

    public void nexon(String color, String regno) {
        System.out.println("Color: " + color);
        System.out.println("Regno: " + regno);
    }

    public void altroz(String color, String fuel) {
        System.out.println("Color: " + color);
        System.out.println("Fuel: " + fuel);
    }
}

public class car5 {
    public static void main(String[] args) {

        Car obj1 = new Car();

        obj1.nexon("Red", "KA-01-AB-1234");
        obj1.altroz("Blue", "Petrol");

    }
}