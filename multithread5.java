class user extends Thread {
    String id;
    String name;
    String source;
    String destination;
    int price;
    int no_captain;

    user(String id, String name, String source, String destination, int price, int no_captain) {
        this.id = id;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.price = price;
        this.no_captain = no_captain;
    }

    public void run() {
        System.out.println("waiting for captain");
        if (no_captain > 0) {
            System.out.println("book");
            try {
                Thread.sleep(5000);
            } catch (Exception e) {
                System.out.println(e);
            }
        }

        else {
            System.out.println("no captain");
        }
    }
}

class captain extends Thread {
    String id;
    String name;
    String app;

    captain(String id, String name, String app) {
        this.id = id;
        this.name = name;
        this.app = app;
    }

    public void run() {
        System.out.println("waiting for user");
        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            System.out.println(e);
        }

        if (app == "uber") {
            System.out.println("accepted");
        } else {
            System.out.println("waiting fro next user");
        }
    }

}

class cab extends Thread {
    String vehiclenumber;
    int no_seats;
    String type;
    int price;

    cab(String vehiclenumber, int no_seats, String type, int price) {
        this.vehiclenumber = vehiclenumber;
        this.no_seats = no_seats;
        this.type = type;
        this.price = price;
    }

    public void run() {
        System.out.println("vehicle number" + " " + vehiclenumber);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("no_of seats is" + " " + no_seats);
        System.out.println("type" + " " + type);
        System.out.println("price" + " " + price);

    }
}

public class multithread5 {
    public static void main(String[] args) {
        user u = new user("a32", "raghu", "hebbal", "yelahanka", 459, 0);
        u.start();
        captain c = new captain("e34", "eshwar", "uber");
        c.start();
        cab b = new cab("e5421", 5, "ac", 459);
        b.start();
    }

}