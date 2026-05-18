class university{
    String name;
    university(String name){
        this.name=name;
    }
    public void universitydetails(){
        System.out.println("University Name: "+name);
    }
}
class college1 extends university{
    String collegeName;
    String address;
    college1(String name, String collegeName, String address){
        super(name);
        this.collegeName=collegeName;
        this.address=address;
    }
    public void college1details(){
        System.out.println("College Name: "+collegeName);
        System.out.println("Address: "+address);
    }
}
class college2 extends university{
    String collegeName;
    String noofdepartments;
    college2(String name, String collegeName, String noofdepartments){
        super(name);
        this.collegeName=collegeName;
        this.noofdepartments=noofdepartments;
    }
    public void college2details(){
        System.out.println("College Name: "+collegeName);
        System.out.println("Number of Departments: "+noofdepartments);
    }
}
class college3 extends university{
    String collegeName;
    String nofstudents;
    college3(String name, String collegeName, String nofstudents){
        super(name);
        this.collegeName=collegeName;
        this.nofstudents=nofstudents;
    }
    public void college3details(){
        System.out.println("College Name: "+collegeName);
        System.out.println("Number of Students: "+nofstudents);
    }
}
public class hirerachical {
    public static void main(String[] args) {
        college1 c1 = new college1("VTU", "PESIT", "BANGALORE");
        c1.universitydetails();
        c1.college1details();
        college2 c2 = new college2("VTU", "RVCE", "10");
        c2.universitydetails();
        c2.college2details();
        college3 c3 = new college3("VTU", "MSRIT", "5000");
        c3.universitydetails();
        c3.college3details();
    }
    
}
