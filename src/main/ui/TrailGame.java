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

    public TrailGame() {
        initializeGame();
        launchGUI();
    }

    // EFFECTS: Initializes game data and JSON readers/writers
    private void initializeGame() {
        leaderboard = new Leaderboard();
        gameManager = new GameManager("Player1"); // Default player name
        gameManagerWriter = new JsonWriter(JSON_STORE_GM);
        gameManagerReader = new JsonReader(JSON_STORE_GM);
        leaderboardWriter = new JsonWriter(JSON_STORE_L);
        leaderboardReader = new JsonReader(JSON_STORE_L);
    }

    // EFFECTS: Launches the GUI (GameFrame)
    private void launchGUI() {
        SwingUtilities.invokeLater(() -> new GameFrame(gameManager, this));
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

    // EFFECTS: Loads the leaderboard from file
    public void loadLeaderboard() {
        try {
            leaderboard = leaderboardReader.readLeaderboard();
            JOptionPane.showMessageDialog(null, "Leaderboard loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading leaderboard!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Entry point for the game
    public static void main(String[] args) {
        new TrailGame();
    }

    // Getter for leaderboard
    public Leaderboard getLeaderboard() {
        return leaderboard;
    }
}
