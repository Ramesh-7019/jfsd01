import java.util.Scanner;   
public class reversearray1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] number = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            number[i] = sc.nextInt();
        }
        System.out.println("Original array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(number[i] + " ");
        }
        System.out.println();
        System.out.println("Reversed array: ");
        for (int i = number.length - 1; i >= 0; i--) {
            System.out.print(number[i] + " ");
        }
        sc.close();
    }
}
