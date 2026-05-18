import java.util.Scanner;

public class ReverseRightTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        for (int i = rows; i >= 1; i--) {

            // print spaces (left side)
            for (int j = 1; j <= rows - i; j++) {
                System.out.print("  ");
            }

            // print stars (right side)
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        sc.close();
    }
}