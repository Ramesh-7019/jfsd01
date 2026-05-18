class student {
    String name= "Ramesh";
    String branch= "CSE";
    int roll_no=45;
    int mobile_no=1234567890;
}


class employee {
    String EMPname="Ramesh";
    String company="Google";
    int id=12345;
    int salary=50000;
    
}






public class class3 {
    public static void main(String[] args) {
        student obj1=new student();
        employee obj2Employee=new employee();
        System.out.println("employee.EMPname: " + obj2Employee.EMPname + ", \n Company: " + obj2Employee.company + ", \n ID: " + obj2Employee.id + ", Salary: " + obj2Employee.salary);
        System.out.println("Name: " + obj1.name + ", Branch: " + obj1.branch + ", Roll No: " + obj1.roll_no + ", Mobile No: " + obj1.mobile_no);
 
    }
    
}
