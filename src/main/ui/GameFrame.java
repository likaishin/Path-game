package ui;

import model.GameManager;

import javax.swing.*;
import java.awt.*;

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
        gamePanel = new GamePanel(gameManager, this);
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
    
        JButton restartButton = new JButton("Restart Game");
        restartButton.addActionListener(e -> {
            gameManager.resetGame();
            gamePanel.repaint();
            gamePanel.requestFocusInWindow();
            updateInfoPanel();
            JOptionPane.showMessageDialog(this, "Game Restarted!");
        });
    
        menuBar.add(optionsMenu);
        menuBar.add(restartButton);
        setJMenuBar(menuBar);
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
