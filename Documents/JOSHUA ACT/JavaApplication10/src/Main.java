
public class Main {
    public static void main(String[] args){
        Character character = new Character (" Yamaoh ");
        character.walk();
        character.walk();
        character.walk();
        character.run();
        character.run();
        character.showStats();
        
        
        Shaman shaman = new Shaman (" Saviar ");
        shaman.walk();
        shaman.walk();
        shaman.walk();
        shaman.run();
        shaman.heal();
        shaman.showStats();
        
        
        
        
        Swordsman swordsman = new Swordsman (" Yasuo ");
        swordsman.walk();
        swordsman.walk();
        swordsman.walk();
        swordsman.run();
        swordsman.run();
        swordsman.slash();
        swordsman.showStats();
    }
}
