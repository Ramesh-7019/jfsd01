class demo{
    public void area(int side){
        System.out.println("Area of square: "+(side*side));
    }
    public void area(int length, int breadth){
        System.out.println("Area of rectangle: "+(length*breadth));
    }
    public void area(float radius){
        System.out.println("Area of circle: "+(3.14*radius*radius));
    }
}

public class methodoverloading1 {
    public static void main(String[] args) {
        demo d = new demo();
        d.area(5);
        d.area(10, 20);
        d.area(7.5f);
    }
}
