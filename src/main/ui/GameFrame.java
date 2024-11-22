package ui;

import model.GameManager;
import model.PlayerDot;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.IOException;

public class GameFrame extends JFrame {

    private GamePanel gamePanel;
    private InfoPanel infoPanel;
    private LeaderboardPanel leaderboardPanel;
    private TrailGame trailGame;
    private GameManager gameManager;

    public GameFrame(GameManager gameManager, TrailGame trailGame) {
        setTitle("Trail Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 800);
        setLayout(new BorderLayout());
    
        this.trailGame = trailGame;
        this.gameManager = gameManager;
    
        initializeComponents();
        addComponents();
        setupMenuBar();
    
        gamePanel.setFocusable(true);
        gamePanel.requestFocusInWindow();
    
        setVisible(true);
    }
    
    private void initializeComponents() {
        gamePanel = new GamePanel(gameManager);
        infoPanel = new InfoPanel(gameManager);
        leaderboardPanel = new LeaderboardPanel(trailGame.getLeaderboard(), gameManager, trailGame);
    }
    
    private void addComponents() {
        add(gamePanel, BorderLayout.CENTER);
        add(infoPanel, BorderLayout.SOUTH);
    }
    
    private void setupMenuBar() {
        JMenuBar menuBar = new JMenuBar();
    
        JMenu optionsMenu = new JMenu("Options");
        JMenuItem leaderboardItem = new JMenuItem("Leaderboard");
        leaderboardItem.addActionListener(e -> showLeaderboard());
        optionsMenu.add(leaderboardItem);
        menuBar.add(optionsMenu);
    
        menuBar.add(createButton("Restart Game", e -> {
            gameManager.resetGame();
            gamePanel.repaint();
            gamePanel.requestFocusInWindow();
            gamePanel.resetTrailVisibility();
            updateInfoPanel();
            JOptionPane.showMessageDialog(this, "Game Restarted!");
        }));
    
        menuBar.add(createButton("Save Game", e -> saveGame()));
        menuBar.add(createButton("Load Game", e -> loadGame()));
        menuBar.add(createButton("Change Color", e -> changeColor()));
    
        setJMenuBar(menuBar);
    }
    
    private JButton createButton(String text, ActionListener actionListener) {
        JButton button = new JButton(text);
        button.addActionListener(actionListener);
        return button;
    }
    
    
    private void changeColor() {
        PlayerDot playerDot = gameManager.getGameBoard().getPlayerDot();
        Color newColor = JColorChooser.showDialog(this, "Choose Dot Color", playerDot.getColor());
        if (newColor != null) {
            playerDot.setColor(newColor.getRed(), newColor.getGreen(), newColor.getBlue());
            gamePanel.repaint();
            gamePanel.requestFocusInWindow();
        }
    }
    
    
    private void saveGame() {
        String saveFilePath = "./data/gameboard.json"; 
        JsonWriter writer = new JsonWriter(saveFilePath);

        try {
            writer.open();
            writer.write(gameManager);
            writer.close();
            JOptionPane.showMessageDialog(this, "Game Saved Successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving game: " + e.getMessage());
        }
    }

    private void loadGame() {
        String loadFilePath = "./data/gameboard.json";
        JsonReader reader = new JsonReader(loadFilePath);
    
        try {
            GameManager loadedGameManager = reader.readGameManager();
            this.gameManager = loadedGameManager;
            gamePanel.updateGameManager(gameManager);
            infoPanel.updateGameManager(gameManager);
            gamePanel.repaint();
            updateInfoPanel();
            gamePanel.requestFocusInWindow();
            JOptionPane.showMessageDialog(this, "Game Loaded Successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading game: " + e.getMessage());
        }
    }
    


    // EFFECTS: shows the leaderboard
    public void showLeaderboard() {
        JFrame leaderboardFrame = new JFrame("Leaderboard");
        leaderboardFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        leaderboardFrame.add(leaderboardPanel);
        leaderboardFrame.pack();
        leaderboardFrame.setLocationRelativeTo(this);
        leaderboardFrame.setVisible(true);
    }

    public LeaderboardPanel getLeaderboardPanel() {
        return leaderboardPanel;
    }

    // MODIFIES: infoPanel
    // EFFECTS: updates infopanel 
    public void updateInfoPanel() {
        infoPanel.updateScore();
        infoPanel.updateLevel();
    }
}
