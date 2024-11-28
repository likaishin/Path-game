package model;

import java.util.List;

import org.json.JSONObject;

import persistence.Writable;

/*
 * Manages the logic behind the progression of the game
 */
public class GameManager implements Writable {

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
        gameBoard.clearPlayerTrail();
        resetPlayerPosition();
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
            resetPlayerPosition();
            generateNewLevel();
            EventLog.getInstance().logEvent(new Event("Progressed to level " + level));
        } else {
            endGame();
        }
    }

    // MODIFIES: playerDot
    // EFFECTS: resets the playerDot position back to the center of the board
    public void resetPlayerPosition() {
        gameBoard.getPlayerDot().setDotColumn(3);
        gameBoard.getPlayerDot().setDotRow(3);
        gameBoard.addToPlayerTrail(new Cell(3, 3));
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
        resetPlayerPosition();
        generateNewLevel();
        EventLog.getInstance().logEvent(new Event("Reset the game"));
    }

    // EFFECTS: checks whether the playertrail length is greater than generated trail length
    public void checkTrailLength() {
        if (gameBoard.getPlayerTrail().size() > gameBoard.getGeneratedTrail().size()) {
            endGame();
        }
    }
    

    public Score getScore() {
        return score;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int gamelevel) {
        this.level = gamelevel;
    }

    public void setGameState(boolean gamestate) {
        gameState = gamestate;
    }

    public void setGameBoard(GameBoard gb) {
        gameBoard = gb;
    }

    public void setScore(Score s) {
        score = s;
    }

    public boolean isGameActive() {
        return gameState;
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }

    // EFFECTS: reuturns GameManager as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("level", level);
        json.put("gameState", gameState);
        json.put("gameBoard", gameBoard.toJson());
        json.put("score", score.toJson());
        return json;
    }
    


}
