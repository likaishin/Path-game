package model;

import java.util.List;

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
        int pathLength = level + 2;
        gameBoard.generateRandomTrail(pathLength);
    }

    // EFFECTS: checks whether player trail is the same as the generated trail
    public boolean isPlayerPathCorrect() {
        List<Cell> playerTrail = gameBoard.getPlayerTrail();
        List<Cell> generatedTrail = gameBoard.getGeneratedTrail();

        if (playerTrail.size() != generatedTrail.size()) {
            return false;
        }

        for (int i = 0; i < playerTrail.size(); i++) {
            if (!playerTrail.get(i).equals(generatedTrail.get(i))) {
                return false;
            }
        }
        return true;
        
    }

    // MODIFIES: this
    // EFFECTS: advances the level if isPlayerPathCorrect() is true, otherwise end the game
    public void nextLevel() {
        if (isPlayerPathCorrect()) {
            int trailLength = gameBoard.getGeneratedTrail().size();
            score.increaseScore(trailLength * level);
            level++;
            gameBoard.clearPlayerTrail(); 
            generateNewLevel();
        } else {
            endGame();
        }
    }

    // MODIFIES: this
    // EFFECTS: ends the game
    public void endGame() {
        gameState = false;
    }

    // MODIFIES: this
    // EFFECTS: resets the game
    public void resetGame() {
        level = 1;
        score.setScore(0);
        gameState = true;
        gameBoard.clearPlayerTrail();
        gameBoard.clearGeneratedTrail();
        generateNewLevel();
    }

    public Score getScore() {
        return score;
    }

    public int getLevel() {
        return level;
    }

    public boolean isGameActive() {
        return gameState;
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }
}
