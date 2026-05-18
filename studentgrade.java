import java.util.Scanner;
public class studentgrade {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         System.out.println("enter marks: ");
          int marks = sc.nextInt();
            
          if(marks>90){
            System.out.println("grade:A");
          }else if(marks>75){
            System.out.println("grade:B");
          }else if(marks>60){
            System.out.println("grade:c");
          }
          else{
            System.out.println("grade:fail");
          }

          sc.close();

        
    }
    
}
