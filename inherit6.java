class bank{
    String IFSCcode;
    bank(String IFSCcode){
        this.IFSCcode=IFSCcode;
    }
    public void bankdetails(){
        System.out.println("IFSC code: "+IFSCcode);
    }
}
class person1 extends bank{
    String name;
    String address;
    person1(String IFSCcode, String name, String address){
        super(IFSCcode);
        this.name=name;
        this.address=address;
    }
    public void person1details(){
        System.out.println("Name: "+name);
        System.out.println("Address: "+address);
    }
}
class person2 extends bank{
    String name;
    int accountNumber;
    person2(String IFSCcode, String name, int accountNumber){
        super(IFSCcode);
        this.name=name;
        this.accountNumber=accountNumber;
    }
    public void person2details(){
        System.out.println("Name: "+name);
        System.out.println("Account Number: "+accountNumber);
    }
}



public class inherit6 {
    public static void main(String[] args) {
        person1 obj1 = new person1("SBIN0001234", "RAMESH", "NAVALAGUND");
        obj1.bankdetails();
        obj1.person1details();
        person2 obj2 = new person2("SBIN0001234", "RAJESH", 123456789);
        obj2.bankdetails();
        obj2.person2details();
    }
    
}
