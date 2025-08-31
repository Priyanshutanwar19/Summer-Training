import java.util.Scanner;
import java.util.ArrayList;

public class Executor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of players");
        int n=sc.nextInt();
        sc.nextLine(); // Consume the newline character
        
        ArrayList<Player> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            System.out.println("Enter the name of player "+(i+1));
           String name=sc.nextLine();
           list.add(new Player(name));
        }
        
        GameEngine ge=new GameEngine(list);
        while(true){
            System.out.println("Do you want to play a round? (1/0)");
            int ip = sc.nextInt();
            if(ip==1){
                ge.playRound();
            }else return;
        }
    }
}