import java.util.Scanner;
public class reverseequilateral {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows for the triangle: ");
        int n = scanner.nextInt();
        for (int i = n; i >= 1; i--) {
            for (int k=n ; k>i; k--){
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }  
            System.out.println();
          

        }
        scanner.close();
    }
}
