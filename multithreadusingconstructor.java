class zepto extends Thread {
    String id;
    String pname;
    int price;

    zepto(String id, String pname, int price) {
        this.id = id;
        this.pname = pname;
        this.price = price;
    }

    public void run() {
        System.out.println("order is conformed from zepto" + " " + id);

        try {
            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("order is packed from zepto");
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("order is on the way from zepto");
        try {
            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("pdetails of zepto " + " " + pname + " " + price);

    }
}

class instamart extends Thread {
    String id;
    String name;
    String quantity;

    instamart(String id, String name, String quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public void run() {
        System.out.println("order conformed with order id from instamart" + " " + id);

        try {
            Thread.sleep(40000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("order packed from instamart");
        try {
            Thread.sleep(40000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("order nearby instamart");
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("order received" + " " + name + " " + quantity);

    }
}

class bigbasket extends Thread {
    String category;
    String name;
    String color;

    bigbasket(String category, String name, String color) {
        this.category = category;
        this.name = name;
        this.color = color;
    }

    public void run() {
        System.out.println("category" + " " + category);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("name of the product" + name);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("color of the product" + " " + color);
    }
}

class game extends Thread {
    String name;
    String load;
    int players;

    game(String name, String load, int players) {
        this.name = name;
        this.load = load;
        this.players = players;
    }

    public void run() {
        System.out.println("game name" + " " + name);
        try {
            Thread.sleep(6000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("loading" + " " + load);
        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("number of players" + players);

    }
}

public class multithreadusingconstructor {
    public static void main(String[] args) {
        zepto z = new zepto("a123r", "carrot", 50);
        z.start();
        try {
            Thread.sleep(6000);
        } catch (Exception e) {
            System.out.println(e);
        }
        instamart i = new instamart("r123", "oreo", "five");
        i.start();
        zepto z1 = new zepto("a123", "apple", 60);
        z1.start();
        bigbasket b = new bigbasket("toys", "teddy", "brown");
        b.start();
        game g = new game("temple run", "loading", 2);
        g.start();

    }
}