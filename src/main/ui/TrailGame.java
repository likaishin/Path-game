package ui;

import model.GameManager;
import model.Leaderboard;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.io.IOException;

public class TrailGame {
    private static final String JSON_STORE_GM = "./data/gameboard.json";
    private static final String JSON_STORE_L = "./data/leaderboard.json";

    private GameManager gameManager;
    private Leaderboard leaderboard;
    private JsonWriter gameManagerWriter;
    private JsonWriter leaderboardWriter;
    private JsonReader gameManagerReader;
    private JsonReader leaderboardReader;
    private GameFrame gameFrame;

    public TrailGame() {
        String playerName = promptForName();
        initializeGame(playerName);
        launchGUI();
    }

    // EFFECTS: prompts the user for a name
    public String promptForName() {
        String playerName = JOptionPane.showInputDialog(
            null,
            "Enter your name:",
            "Player Name",
            JOptionPane.QUESTION_MESSAGE
        );

        if (playerName == null || playerName.trim().isEmpty()) {
            playerName = "Player1";
        }

        return playerName.trim();
    }

    // EFFECTS: initializes the game
    public void initializeGame(String playerName) {
        leaderboard = new Leaderboard();
        gameManager = new GameManager(playerName);
        gameManagerWriter = new JsonWriter(JSON_STORE_GM);
        gameManagerReader = new JsonReader(JSON_STORE_GM);
        leaderboardWriter = new JsonWriter(JSON_STORE_L);
        leaderboardReader = new JsonReader(JSON_STORE_L);
    }

    // EFFECTS: Launches the GUI (GameFrame)
    private void launchGUI() {
        SwingUtilities.invokeLater(() -> gameFrame = new GameFrame(gameManager, this));
    }

    // EFFECTS: Saves the game state to file
    public void saveGameState() {
        try {
            gameManagerWriter.open();
            gameManagerWriter.write(gameManager);
            gameManagerWriter.close();
            JOptionPane.showMessageDialog(null, "Game state saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving game state!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // EFFECTS: Loads the game state from file
    public void loadGameState() {
        try {
            gameManager = gameManagerReader.readGameManager();
            JOptionPane.showMessageDialog(null, "Game state loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading game state!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // EFFECTS: Saves the leaderboard to file
    public void saveLeaderboard() {
        try {
            leaderboardWriter.open();
            leaderboardWriter.writeLeaderboard(leaderboard);
            leaderboardWriter.close();
            JOptionPane.showMessageDialog(null, "Leaderboard saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving leaderboard!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // EFFECTS: loads leaderboard from file
    public void loadLeaderboard() {
        try {
            Leaderboard loadedLeaderboard = leaderboardReader.readLeaderboard();
            leaderboard = loadedLeaderboard; 

            SwingUtilities.invokeLater(() -> {
                if (gameFrame.getLeaderboardPanel() != null) {
                    gameFrame.getLeaderboardPanel().setLeaderboard(leaderboard);
                    gameFrame.getLeaderboardPanel().updateLeaderboardDisplay();
                }
            });
    
            JOptionPane.showMessageDialog(null, "Leaderboard loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading leaderboard!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    

    public Leaderboard getLeaderboard() {
        return leaderboard;
    }
}
