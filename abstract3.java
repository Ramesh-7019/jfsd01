abstract class bank{
    int transactionid;
    int amount;
    bank(int transactionid, int amount){
        this.transactionid = transactionid;
        this.amount = amount;
    
    }
    abstract void display();
    public void success(){
        System.out.println("Transaction successful.");
    }
}
class store extends bank{
    String storeName;
    store(int transactionid, int amount, String storeName){
        super(transactionid, amount);
        this.storeName = storeName;
    }
    public void display(){
        System.out.println("Transaction ID: "+transactionid);
        System.out.println("Amount: $"+amount);
        System.out.println("Store Name: "+storeName);
    }
}
class refund extends bank{
    String refundReason;
    refund(int transactionid, int amount, String refundReason){
        super(transactionid, amount);
        this.refundReason = refundReason;
    }
    public void display(){
        System.out.println("Transaction ID: "+transactionid);
        System.out.println("Amount: $"+amount);
        System.out.println("Refund Reason: "+refundReason);
    }
}
public class abstract3 {
    public static void main(String[] args) {
        store s = new store(12345, 250, "Amazon");
        refund r = new refund(54321, 100, "Defective product");
        
        System.out.println("Store Transaction Details:");
        s.display();
        s.success();
        
        System.out.println("\nRefund Transaction Details:");
        r.display();
        r.success();
    }
    
}
