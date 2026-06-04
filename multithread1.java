class zomato extends Thread{
    public void run(){
        for(int i=0;i<5;i++) {
            System.out.println("order conformed zomato");
        }
    }
}
class swiggy extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("order conformed swiggy");
        }
    }
}

public class multithread1 { //this is wwith the help of class
    public static void main(String[]args){
        zomato sc=new zomato();
        swiggy sc1=new swiggy();
        sc.start();
        sc1.start();
    }
}