import java.util.Scanner;
public class array3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] number = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            number[i] = sc.nextInt();
        }
        int max = number[0];
        for (int i = 0; i < n; i++) {
            if (number[i] > max) {
                max = number[i];
            }
        }
        System.out.println("Maximum element in the array: " + max);
        sc.close();
    }
}

