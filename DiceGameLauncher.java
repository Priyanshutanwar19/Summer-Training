import javax.swing.*;
import java.util.Scanner;

public class DiceGameLauncher {
    public static void main(String[] args) {
        System.out.println("=== DICE GAME LAUNCHER ===");
        System.out.println("Choose your preferred interface:");
        System.out.println("1. Console Mode (Text-based)");
        System.out.println("2. GUI Mode (Graphical Interface)");
        System.out.println("Enter your choice (1 or 2):");
        
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        
        switch (choice) {
            case 1:
                System.out.println("Starting Console Mode...");
                Executor.main(args);
                break;
            case 2:
                System.out.println("Starting GUI Mode...");
                SwingUtilities.invokeLater(() -> new DiceGameGUI());
                break;
            default:
                System.out.println("Invalid choice. Starting Console Mode by default...");
                Executor.main(args);
                break;
        }
        
        scanner.close();
    }
}
