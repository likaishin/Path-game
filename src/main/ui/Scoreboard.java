package ui;

// adapted from snake game lab (ScorePanel)

import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JPanel;

//adapted from ScorePanel class in snake game app lab

public class Scoreboard extends JPanel {
    private static final int LEVEL_LABEL_WIDTH = 500;
    private static final int SCORE_LABEL_WIDTH = 100;
    private static final int LABEL_HEIGHT = 30;
    private static final String LEVEL_LABEL_STRING = "level: ";
    private static final String SCORE_LABEL_STRING = "score: ";

    private JLabel levelLabel;
    private JLabel scoreLabel;

    public Scoreboard() {
        levelLabel = new JLabel(LEVEL_LABEL_STRING + "1");
        scoreLabel = new JLabel(SCORE_LABEL_STRING + "0");
        levelLabel.setPreferredSize(new Dimension(LEVEL_LABEL_WIDTH, LABEL_HEIGHT));
        scoreLabel.setPreferredSize(new Dimension(SCORE_LABEL_WIDTH, LABEL_HEIGHT));
        add(levelLabel);
        add(scoreLabel);

        }

        public void update(int level, int score) {
            levelLabel.setText(LEVEL_LABEL_STRING + level);
            scoreLabel.setText(SCORE_LABEL_STRING + score);
            repaint();
        }
    }

