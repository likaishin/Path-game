package model;

public class GameBoard {
    public static final int BOARD_COL = 7;
    public static final int BOARD_ROW = 7;

    private PlayerDot playerDot;
    private Score score;


    // EFFECTS: playerDot is at the center of the screen
    public GameBoard(String x){
        playerDot = new PlayerDot(new Cell(GameBoard.BOARD_COL / 2, GameBoard.BOARD_ROW / 2));
        score = new Score(x);
    }

}