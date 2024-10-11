package model;

// adapted from snake game lab
/*
 * Represents the grid on which the game is played of size BOARD_COL * BOARD_ROW
 */

import java.awt.Color;

public class GameBoard {
    public static final int BOARD_COL = 7;
    public static final int BOARD_ROW = 7;

    private PlayerDot playerDot;
    private Score score;


    // EFFECTS: playerDot is at the center of the screen
    public GameBoard(String x) {
        playerDot = new PlayerDot(new Cell(GameBoard.BOARD_COL / 2, GameBoard.BOARD_ROW / 2), new Color(0,0,0));
        score = new Score(x);
    }

    public PlayerDot getPlayerDot() {
        return this.playerDot;
    }

    public Boolean isOver() {
        return (playerDot.getDotColumn() < 0);
    }

    public Score getScore() {
        return this.score;
    }
}