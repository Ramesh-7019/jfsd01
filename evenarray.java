import java.util.Scanner;
public class evenarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
       
        int[] number = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            number[i] = sc.nextInt();
        }
        System.out.println("Even numbers in the array: ");
         int even = 0; 
         int odd = 0;
        for (int i = 0; i < n; i++) {
            if (number[i] % 2 == 0)
                 {
                even++;
                
            }
            else
                 {
                odd++;
                
            }
            
        }
        System.out.println(  even);
            System.out.println(  odd);

        sc.close();
    }
    
}
