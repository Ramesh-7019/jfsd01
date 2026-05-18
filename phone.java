import java.util.Scanner;

class mobile{
    
    public void mobiledetails(String Name, String RAM, String ROM, String Color){
        System.out.println("mobile name: "+Name);
        System.out.println("Mobile RAM: "+RAM);
        System.out.println("Mobile ROM: "+ROM);
        System.out.println("Mobile Color: "+Color);
    }
    public void message(int battery){
        if(battery<20){
            System.out.println("Battery is low");
        }else if (battery>=20 && battery<50){
            System.out.println("Battery is medium");
        }else{
            System.out.println("Battery is high");
        }
    }
}


public class phone {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter battery level: ");
        int battery=sc.nextInt();
        mobile m1=new mobile();
       
        m1.mobiledetails("Redmi Note 12 Pro", "8GB", "128GB", "Blue");
        m1.message(battery);
        sc.close();
    }
    
}
