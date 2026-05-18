class game{
    private String playername="Ramesh";
    private int health=15;
    private int level=1;
    public String getPlayername(){
        return playername;
    }
    public int getHealth(){
        return health;
    }
    public int getLevel(){
        return level;
    }
    public String setPlayername(String playername){
        this.playername = playername;
        return playername;
    }
    public int setHealth(int health){
        this.health = health;
        if(health<=20){
            System.out.println("Health is low. Please take care!");
        }
        else{
            System.out.println("Health is good. Keep playing!");
        }
        return health;
    }
    public int setLevel(int level){
        this.level = level;
        return level;
    }


}
public class encapsulation3 {
    public static void main(String[] args) {
        game obj = new game();
        System.out.println("Player Name: "+obj.getPlayername());
        System.out.println("Health: "+obj.getHealth());
        System.out.println("Level: "+obj.getLevel());
        
        obj.setPlayername("Ramesh Navalgund");
        obj.setHealth(80);
        obj.setLevel(2);
        
        System.out.println("\nUpdated Player Name: "+obj.getPlayername());
        System.out.println("Updated Health: "+obj.getHealth());
        System.out.println("Updated Level: "+obj.getLevel());
    
    }
    
}
