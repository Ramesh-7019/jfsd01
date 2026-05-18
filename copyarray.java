import java.util.Scanner;
public class copyarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] number = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            number[i] = sc.nextInt();
        }
        int originalarray[] = number;
        
        int[] copy = new int[n];
        for (int i = 0; i < n; i++) {
            copy[i] = number[i];
        }
        System.out.println("Copied array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(copy[i] + " ");
        }
        sc.close();
    }
    
}
