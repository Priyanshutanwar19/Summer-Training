import java.util.Random;

//exposes an api that allows for a player to roll a dice and get a random number between 1 and 6
public class Dice {
    private Random rand;
    
    public Dice() {
        rand = new Random();
    }
    
    public int roll() {
        return rand.nextInt(6) + 1;
    }
}