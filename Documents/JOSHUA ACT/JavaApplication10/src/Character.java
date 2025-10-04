
public class Character {
    String name;
    int health;
    int stamina;
    int mana;
    
    Character(String name){
        this.name = name;
        this.health = 100;
        this.stamina = 100;
        this.mana = 100;
    }
    void walk(){
        stamina -= 1;
        System.out.println( name + " walked, Stamina decreased by 1 ");
        
    }
    void run(){
        stamina -= 3;
                System.out.println( name + " ran, Stamina decreased by 3 ");
                

    }void showStats() {
                                System.out.println("==================================");
        
                                          System.out.println( "STATS OF " + name);
                                          System.out.println( "Health:" + health);
                                          System.out.println( "Stamina:" + stamina);
                                          System.out.println( "Mana:" + mana);

                                System.out.println("==================================");


    }
}
