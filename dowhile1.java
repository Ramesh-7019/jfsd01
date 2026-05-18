import java.util.Scanner;
public class dowhile1 {
    public static void main(String[] args) {
        System.out.println("Enter number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int i=1;
        do
        {
            System.out.println(i);
            i++;
        }while(i<=n);
        sc.close();
    }
    
}
