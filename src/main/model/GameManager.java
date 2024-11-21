package model;
/*
 * Manages the logic behind the progression of the game
 */
public class GameManager {

    private GameBoard gameboard;
    private Score score;
    private int level;
    private boolean gameState;

    public GameManager(String playerName) {
        this.gameboard = new GameBoard(playerName);
        this.score = new Score(playerName);
        this.level = 1;
        this.gameState = true;
        generateNewLevel();
    }

    public void generateNewLevel() {

    }
}
