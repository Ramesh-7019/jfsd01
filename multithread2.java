class zomato1 implements Runnable {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("order from zomato");
        }
    }
}

class swiggy1 implements Runnable {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("order from swiggy");
        }
    }
}

public class multithread2 {
    public static void main(String[] args) {
        zomato sc = new zomato();
        swiggy sc1 = new swiggy();
        Thread t1 = new Thread(sc);
        Thread t2 = new Thread(sc1);
        t1.start();
        try {
            Thread.sleep(7000);
        } catch (Exception e) {
            System.out.println(e);
        }
        t2.start();
    }
}