class abc2{
        private String name="banana";
        private int price=100;
        public void getName(){
           System.out.println(name);
        }
        public void getPrice(){
            System.out.println(price);
        }
        public void setName(String name){
            this.name = name;
            System.out.println(name);
            
        }
        public void setPrice(int price){
            this.price = price;
            System.out.println(price);
            
        }
}
public class encapsulation2 {
    public static void main(String[] args) {
        abc2 obj = new abc2();
        obj.getName();
        obj.getPrice();
        
        obj.setName("kasmir banana");
        obj.setPrice(150);
        
    
    }
    
}
