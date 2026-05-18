interface i{
    default void java(){
        System.out.println("this is default");
    }
    static void demo(){
        System.out.println("this is static");
    }
}
class j implements i{

}



public class java81 {
    public static void main (String[] args){
        j obj= new j();
        obj.java();
        i.demo();
    }   

    
}
