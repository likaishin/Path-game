package ui;

import model.GameManager;
import model.Leaderboard;
import model.Score;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.stream.Collectors;

public class LeaderboardPanel extends JPanel {

    private Leaderboard leaderboard;
    private GameManager gameManager;
    private JTextArea leaderboardArea;
    private JButton addButton;
    private JButton saveButton;
    private JButton loadButton;
    private JButton filterButton;
    private JTextField filterField;
    private TrailGame trailGame;

    public LeaderboardPanel(Leaderboard leaderboard, GameManager gameManager, TrailGame trailGame) {
        this.leaderboard = leaderboard;
        this.gameManager = gameManager;
        this.trailGame = trailGame;
    
        setLayout(new BorderLayout(10, 10));
    
        initializeLeaderboardArea();
        add(createButtonPanel(), BorderLayout.SOUTH);
    
        updateLeaderboardDisplay();
    }
    
    // EFFECTS: initializes the JTextArea
    private void initializeLeaderboardArea() {
        leaderboardArea = new JTextArea(10, 30);
        leaderboardArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(leaderboardArea);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    //EFFECTS: creates a JPanel 
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));
    
        addButton = createButton("Add Score to Leaderboard", e -> addScore());
        saveButton = createButton("Save Leaderboard", e -> trailGame.saveLeaderboard());
        loadButton = createButton("Load Leaderboard", e -> trailGame.loadLeaderboard());
        filterButton = createButton("Filter by Name", e -> filterLeaderboard());
        filterField = new JTextField();
    
        buttonPanel.add(addButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        buttonPanel.add(new JLabel("Filter by Name:"));
        buttonPanel.add(filterField);
        buttonPanel.add(filterButton);
    
        return buttonPanel;
    }
    
    // EFFECTS: creates JButton
    private JButton createButton(String text, ActionListener actionListener) {
        JButton button = new JButton(text);
        button.addActionListener(actionListener);
        return button;
    }
    
    // MODIFIES: leaderboard
    // EFFECTS: Adds the user's score to the leaderboard
    public void addScore() {
        String playerName = gameManager.getScore().getPlayerName();
        int scoreValue = gameManager.getScore().getScoreNum();

        Score newScore = new Score(playerName);
        newScore.setScore(scoreValue);
        leaderboard.addScore(newScore);

        updateLeaderboardDisplay();
        JOptionPane.showMessageDialog(this, "Score added to leaderboard!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // EFFECTS: Updates the leaderboard display with the full list or filtered results
    public void updateLeaderboardDisplay() {
        updateLeaderboardDisplay(leaderboard.getScores());
    }

    // MODIFIES: leaderboardArea
    // EFFECTS: Updates the leaderboard display with the given scores
    private void updateLeaderboardDisplay(List<Score> scores) {
        StringBuilder sb = new StringBuilder();
        for (Score score : scores) {
            sb.append(score.getPlayerName()).append(": ").append(score.getScoreNum()).append("\n");
        }
        leaderboardArea.setText(sb.toString());
    }

    // EFFECTS: Filters the leaderboard by the name entered in the filter field
    private void filterLeaderboard() {
        String name = filterField.getText().trim();
        if (name.isEmpty()) {
            updateLeaderboardDisplay(leaderboard.getScores());
        } else {
            List<Score> filteredScores = leaderboard.getScores().stream()
                    .filter(score -> score.getPlayerName().equalsIgnoreCase(name))
                    .collect(Collectors.toList());
            if (filteredScores.isEmpty()) {
                leaderboardArea.setText("No scores found for name: " + name);
            } else {
                updateLeaderboardDisplay(filteredScores);
            }
        }
    }

    public void setLeaderboard(Leaderboard leaderboard) {
        this.leaderboard = leaderboard;
    }
}
