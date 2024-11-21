package model;
/*
 * Manages the logic behind the progression of the game
 */
public class GameManager {

    private GameBoard gameBoard;
    private Score score;
    private int level;
    private boolean gameState;

    public GameManager(String playerName) {
        this.gameBoard = new GameBoard(playerName);
        this.score = new Score(playerName);
        this.level = 1;
        this.gameState = true;
        generateNewLevel();
    }

    // MODIFIES: this
    // EFFECTS: creates a new trail for the current level
    public void generateNewLevel() {
        //stub
    }

    // EFFECTS: checks whether player trail is the same as the generated trail
    public boolean isPlayerPathCorrect() {
        return false; // stub
    }

    // MODIFIES: this
    // EFFECTS: advances the level if isPlayerPathCorrect() is true, otherwise end the game
    public void nextLevel() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: ends the game
    public void endGame() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: resets the game
    public void resetGame() {
        // stub
    }

    public Score getScore() {
        return new Score("");
    }

    public int getLevel() {
        return 0;
    }

    public boolean getGameState() {
        return false;
    }

    public GameBoard getGameBoard() {
        return new GameBoard("");
    }
}
