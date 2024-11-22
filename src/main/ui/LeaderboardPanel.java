package ui;

import model.GameManager;
import model.Leaderboard;
import model.Score;


import javax.swing.*;
import java.awt.*;


public class LeaderboardPanel extends JPanel {

    private Leaderboard leaderboard;
    private GameManager gameManager;
    private JTextArea leaderboardArea;
    private JButton addButton;
    private JButton saveButton;
    private JButton loadButton;
    private TrailGame trailGame;

    public LeaderboardPanel(Leaderboard leaderboard, GameManager gameManager, TrailGame trailGame) {
        this.leaderboard = leaderboard;
        this.gameManager = gameManager;
        this.trailGame = trailGame;
        setLayout(new BorderLayout(10, 10));
        leaderboardArea = new JTextArea(10, 30);
        leaderboardArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(leaderboardArea);
        add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        addButton = new JButton("Add Score to Leaderboard");
        saveButton = new JButton("Save Leaderboard");
        loadButton = new JButton("Load Leaderboard");
        buttonPanel.add(addButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        add(buttonPanel, BorderLayout.SOUTH);
        addButton.addActionListener(e -> addScore());
        saveButton.addActionListener(e -> trailGame.saveLeaderboard());
        loadButton.addActionListener(e -> trailGame.loadLeaderboard());
        updateLeaderboardDisplay();
    }

    // MODIFIES: leadboard
    // EFFECTS: adds the user's score onto the leaderboard
    public void addScore() {
        String playerName = gameManager.getScore().getPlayerName();
        int scoreValue = gameManager.getScore().getScoreNum();

        Score newScore = new Score(playerName);
        newScore.setScore(scoreValue);
        leaderboard.addScore(newScore);

        updateLeaderboardDisplay();
        JOptionPane.showMessageDialog(this, "Score added to leaderboard!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // EFFECTS: updates the leaderboard display
    public void updateLeaderboardDisplay() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < leaderboard.getSize(); i++) {
            Score score = leaderboard.getScoreIndex(i);
            sb.append(score.getPlayerName()).append(": ").append(score.getScoreNum()).append("\n");
        }
        leaderboardArea.setText(sb.toString());
    }

    public void setLeaderboard(Leaderboard leaderboard) {
        this.leaderboard = leaderboard;
    }
}
