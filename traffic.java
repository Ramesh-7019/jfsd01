import java.util.Scanner;
public class traffic {
    public static void main(String[] args) {
        System.out.println("Enter traffic light color (R/Y/G): " );
        Scanner sc = new Scanner(System.in);
        char c = sc.next().charAt(0);
        switch (c) {
            case 'R':
                System.out.println("stop");
                break;
            case 'Y':
                System.out.println("wait");
                break;
            case 'G':
                System.out.println("go");
                break;  
            default:
                System.out.println("invalid color");

                
        }
        sc.close();





    }
    
}
