import java.util.Scanner;

class bankacc{
    int balance=1000;
    public void deposit(int amount){
        balance+=amount;
        System.out.println("Amount deposited: "+amount);
        System.out.println("Total balance: "+balance);
    }
    public void withdraw(int amount){
        if(amount>balance){
            System.out.println("Insufficient balance");
        }else{
            balance=balance-amount;
            System.out.println("Amount withdrawn: "+amount);
            System.out.println("Total balance: "+balance);
        }
    }
}



public class bank {
    public static void main(String[] args) {
        bankacc account=new bankacc();
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter amount to deposit: ");
        int a=sc.nextInt();
        account.deposit(a);
        System.out.print("Enter amount to withdraw: ");
        int b=sc.nextInt();
        account.withdraw(b);
        sc.close();
    }
    
}
