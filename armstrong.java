import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {

        System.out.print("Enter number: ");
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;
        int sum = 0;

        while (n > 0) {
            int d = n % 10;
            sum = sum + (d * d * d);
            n = n / 10;
        }

        
        if (temp == sum) {
            System.out.println("Number is Armstrong");
        } else {
            System.out.println("Number is not Armstrong");
        }

        sc.close(); 
    }
}