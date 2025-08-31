import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class DiceGameGUI extends JFrame {
    private ArrayList<Player> players;
    private GameEngine gameEngine;
    private JTextArea gameLog;
    private JPanel playersPanel;
    private JButton playRoundButton;
    private JButton showResultsButton;
    private JButton addPlayerButton;
    private JButton resetGameButton;
    private JLabel statusLabel;
    
    public DiceGameGUI() {
        players = new ArrayList<>();
        gameEngine = new GameEngine(players);
        gameEngine.setUseGUI(true);
        
        setTitle("Dice Game - Multiplayer Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        setVisible(true);
    }
    
    private void initializeComponents() {
        // Main panels
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top panel for controls
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        topPanel.setBorder(BorderFactory.createTitledBorder("Game Controls"));
        
        addPlayerButton = createStyledButton("Add Player", new Color(70, 130, 180));
        playRoundButton = createStyledButton("Play Round", new Color(34, 139, 34));
        showResultsButton = createStyledButton("Show Results", new Color(255, 140, 0));
        resetGameButton = createStyledButton("Reset Game", new Color(220, 20, 60));
        
        topPanel.add(addPlayerButton);
        topPanel.add(playRoundButton);
        topPanel.add(showResultsButton);
        topPanel.add(resetGameButton);
        
        // Center panel for players
        playersPanel = new JPanel();
        playersPanel.setLayout(new BoxLayout(playersPanel, BoxLayout.Y_AXIS));
        playersPanel.setBorder(BorderFactory.createTitledBorder("Players"));
        
        JScrollPane playersScrollPane = new JScrollPane(playersPanel);
        playersScrollPane.setPreferredSize(new Dimension(300, 200));
        
        // Right panel for game log
        gameLog = new JTextArea();
        gameLog.setEditable(false);
        gameLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        gameLog.setBackground(new Color(248, 248, 248));
        
        JScrollPane logScrollPane = new JScrollPane(gameLog);
        logScrollPane.setBorder(BorderFactory.createTitledBorder("Game Log"));
        
        // Bottom panel for status
        statusLabel = new JLabel("Welcome to Dice Game! Add players to start.");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        
        // Layout
        JPanel centerPanel = new JPanel(new BorderLayout(10, 0));
        centerPanel.add(playersScrollPane, BorderLayout.WEST);
        centerPanel.add(logScrollPane, BorderLayout.CENTER);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(statusLabel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void setupLayout() {
        // Layout is already set up in initializeComponents
    }
    
    private void setupEventHandlers() {
        addPlayerButton.addActionListener(e -> addPlayer());
        playRoundButton.addActionListener(e -> playRound());
        showResultsButton.addActionListener(e -> showResults());
        resetGameButton.addActionListener(e -> resetGame());
    }
    
    private void addPlayer() {
        String playerName = JOptionPane.showInputDialog(this, 
            "Enter player name:", "Add Player", JOptionPane.PLAIN_MESSAGE);
        
        if (playerName != null && !playerName.trim().isEmpty()) {
            Player newPlayer = new Player(playerName.trim());
            players.add(newPlayer);
            gameEngine = new GameEngine(players); // Update game engine
            gameEngine.setUseGUI(true);
            updatePlayersDisplay();
            logMessage("Player '" + playerName + "' added to the game.");
            updateStatus("Player added. Ready to play!");
        }
    }
    
    private void playRound() {
        if (players.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please add at least one player first!", 
                "No Players", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        logMessage("=== NEW ROUND ===");
        gameEngine.playRound();
        String output = gameEngine.getOutput();
        logMessage(output);
        updatePlayersDisplay();
        updateStatus("Round completed! Check results.");
    }
    
    private void showResults() {
        if (players.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No players in the game!", 
                "No Players", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        logMessage("=== FINAL RESULTS ===");
        gameEngine.showResult();
        String output = gameEngine.getOutput();
        logMessage(output);
        updateStatus("Results displayed.");
    }
    
    private void resetGame() {
        int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to reset the game? This will clear all players and scores.",
            "Reset Game", JOptionPane.YES_NO_OPTION);
            
        if (choice == JOptionPane.YES_OPTION) {
            players.clear();
            gameEngine = new GameEngine(players);
            gameEngine.setUseGUI(true);
            updatePlayersDisplay();
            gameLog.setText("");
            logMessage("Game reset. All players and scores cleared.");
            updateStatus("Game reset. Add new players to start.");
        }
    }
    
    private void updatePlayersDisplay() {
        playersPanel.removeAll();
        
        if (players.isEmpty()) {
            JLabel noPlayersLabel = new JLabel("No players added yet");
            noPlayersLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            playersPanel.add(noPlayersLabel);
        } else {
            for (Player player : players) {
                JPanel playerPanel = createPlayerPanel(player);
                playersPanel.add(playerPanel);
                playersPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            }
        }
        
        playersPanel.revalidate();
        playersPanel.repaint();
    }
    
    private JPanel createPlayerPanel(Player player) {
        JPanel panel = new JPanel(new BorderLayout(5, 0));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        panel.setBackground(new Color(245, 245, 245));
        
        JLabel nameLabel = new JLabel(player.showName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        
        JLabel winsLabel = new JLabel("Wins: " + player.showWins());
        winsLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        winsLabel.setForeground(new Color(100, 100, 100));
        
        panel.add(nameLabel, BorderLayout.WEST);
        panel.add(winsLabel, BorderLayout.EAST);
        
        return panel;
    }
    
    private void logMessage(String message) {
        gameLog.append(message + "\n");
        gameLog.setCaretPosition(gameLog.getDocument().getLength());
    }
    
    private void updateStatus(String message) {
        statusLabel.setText(message);
    }
    
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new DiceGameGUI());
    }
}
