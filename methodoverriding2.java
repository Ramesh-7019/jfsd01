class iciciloan{
    public double interest(){
        return 9.5;
    }
}
class vehicleloan extends iciciloan{
    public double interest(){
        return 7.5;
    }
}
class educationloan extends iciciloan{
    public double interest(){
        return 5.5;
    }
}
class personalloan extends iciciloan{
    public double interest(){
        return 12.5;
    }
}

public class methodoverriding2 {
    public static void main(String[] args) {
        vehicleloan v = new vehicleloan();
        educationloan e = new educationloan();
        personalloan p = new personalloan();
        
        System.out.println("Vehicle loan interest: "+v.interest());
        System.out.println("Education loan interest: "+e.interest());
        System.out.println("Personal loan interest: "+p.interest());
    }
    
}
