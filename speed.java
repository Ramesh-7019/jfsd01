import java.util.Scanner;
class car{
    int speed=50;
    public void carspeed(int m)
    {
        speed=speed+m;
        System.out.println("speed of the car is: "+speed+"km/hr");
    }
}


public class speed {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Increase the acccelerator: ");
        car obj1 = new car();
        int n= sc.nextInt();
        obj1.carspeed(n);
        sc.close();
    }
    
   
}
