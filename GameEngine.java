import java.util.ArrayList;

//1.playround
//2.show result

public class GameEngine {
    ArrayList<Player> arr;
    Dice dice;
    private StringBuilder outputBuffer;
    private boolean useGUI;
    
    public GameEngine(ArrayList<Player> list){
        arr = list;
        dice = new Dice();
        outputBuffer = new StringBuilder();
        useGUI = false;
    }
    
    public void setUseGUI(boolean useGUI) {
        this.useGUI = useGUI;
    }
    
    public String getOutput() {
        String output = outputBuffer.toString();
        outputBuffer.setLength(0);
        return output;
    }
    
    private void output(String message) {
        if (useGUI) {
            outputBuffer.append(message).append("\n");
        } else {
            System.out.println(message);
        }
    }

    public void playRound(){
        int highestScore = 0;
        Player winPlayer = null;
        
        for(Player P: arr){
            int n = dice.roll();
            output(P.showName() + " rolled: " + n);
            
            if(n > highestScore){
                highestScore = n;
                winPlayer = P;
            } else if(n == highestScore){
                winPlayer = null;
            }
        }
        
        if(winPlayer != null){
            output("The Player who won this round is: " + winPlayer.showName());
            winPlayer.incrementWins();
        } else {
            output("It's a tie! No winner this round.");
        }
    }
    
    public void showResult(){
        for(Player P: arr){
            output(P.showName() + " has won " + P.showWins() + " rounds");
        }
    }
}
