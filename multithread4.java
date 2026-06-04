class employees extends Thread {
    String id;
    String name;
    String role;
    String companyname;
    String deptname;

    employees(String id, String name, String role, String companyname, String deptname) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.companyname = companyname;
        this.deptname = deptname;
    }

    public void run() {
        System.out.println("id" + " " + id);
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("name" + " " + name);
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("role" + " " + role);
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("companyname" + " " + companyname);
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("deptname" + " " + deptname);
    }
}

class company extends Thread {
    String name;
    String branch;
    String address;

    company(String name, String branch, String address) {
        this.name = name;
        this.branch = branch;
        this.address = address;
    }

    public void run() {
        System.out.println("company name" + " " + name);
        try {
            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("branch" + " " + branch);
        try {
            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("address" + " " + address);

    }
}

public class multithread4 {
    public static void main(String[] args) {
        employees e = new employees("a1", "ruchitha", "developer", "ey", "development");
        e.start();
        try {
            Thread.sleep(6000);
        } catch (Exception e1) {
            System.out.println(e);
        }
        employees e1 = new employees("a2", "rishi", "tester", "accenture", "testing");
        e1.start();
        try {
            Thread.sleep(4000);
        } catch (Exception e2) {
            System.out.println(e);
        }
        employees e2 = new employees("a3", "ram", "designer", "unlox", "uidesign");
        e2.start();
        company c = new company("unlox", "graphic designing", "brookfield");
        c.start();
        try {
            Thread.sleep(4000);
        } catch (Exception e3) {
            System.out.println(e);
        }
        company c1 = new company("infosys", "testing", "whitefield");
        c1.start();
        company c2 = new company("wipro", "development", "chennai");
        c2.start();
    }
}