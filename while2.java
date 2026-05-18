import java.util.Scanner;
public class while2 {
    public static void main(String[] args) {
        System.out.println("Enter number: " );
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=1;
        int sum=0;
        while(i<=n){
            sum=sum+i;
            i++;
        }
        System.out.println("Sum is "  +sum);
        int avg=sum/n;
        System.out.println("avaerage is" +avg);

        sc.close();

        
    }
    
}
