package ui;

import model.GameManager;

import javax.swing.*;
import java.awt.*;

public class InfoPanel extends JPanel {
    private JLabel scoreLabel;
    private JLabel levelLabel;
    private JLabel messageLabel;
    private GameManager gameManager;

    public InfoPanel(GameManager gameManager) {
        this.gameManager = gameManager;
        setLayout(new GridLayout(1, 3, 10, 10));
        setPreferredSize(new Dimension(700, 50));

        scoreLabel = new JLabel("Score: 0");
        levelLabel = new JLabel("Level: 1");
        messageLabel = new JLabel("Follow the trail!");

        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        levelLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        add(scoreLabel);
        add(levelLabel);
        add(messageLabel);

        Font font = new Font("Arial", Font.BOLD, 16);
        scoreLabel.setFont(font);
        levelLabel.setFont(font);
        messageLabel.setFont(font);
    }

    // EFFECTS: Updates the score display
    public void updateScore() {
        int score = gameManager.getScore().getScoreNum();
        scoreLabel.setText("Score: " + score);
        revalidate();
        repaint();
    }

    // EFFECTS: Updates the level display
    public void updateLevel() {
        int level = gameManager.getLevel();
        levelLabel.setText("Level: " + level);
        revalidate();
        repaint();
    }

    // EFFECTS: Updates the message display
    public void updateMessage(String message) {
        messageLabel.setText(message);
        revalidate();
        repaint();
    }

    // EFFECTS: Updates the gameManager
    public void updateGameManager(GameManager gameManager) {
        this.gameManager = gameManager;
        updateScore();
        updateLevel();
        revalidate();
        repaint();
    }
}
