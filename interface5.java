interface c1{
    void c1details(String companyname, String address);
}
interface c2 extends c1{
    void c2details(String Empname, int Empsalary ,String Emprole);
}
interface c3 extends c1{
    void c3details(String departmentname, String projectname);
}
class child implements c2,c3{
    public void c1details(String companyname, String address){
        System.out.println("Company Name: " + companyname);
        System.out.println("Address: " + address);
    }
    public void c2details(String Empname, int Empsalary ,String Emprole){
        System.out.println("Employee Name: " + Empname);
        System.out.println("Employee Salary: " + Empsalary);
        System.out.println("Employee Role: " + Emprole);
    }
    public void c3details(String departmentname, String projectname){
        System.out.println("Department Name: " + departmentname);
        System.out.println("Project Name: " + projectname);
    }
}
public class interface5 {
    public static void main(String[] args) {
        child obj = new child();
        obj.c1details("Tech Company", "123 Main St");
        obj.c2details("John Doe", 5000, "Software Engineer");
        obj.c3details("IT Department", "Project Alpha");
    }
    
}
