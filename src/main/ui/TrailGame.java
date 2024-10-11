package ui;

import model.Cell;
import model.GameBoard;
import model.Leaderboard;

import java.util.Scanner;

import javax.swing.JFrame;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


public class TrailGame extends JFrame{

    private static final int WIDTH = GameBoard.BOARD_COL * Cell.CELL_PIXLES;
    private static final int HEIGHT = GameBoard.BOARD_ROW * Cell.CELL_PIXLES;

    private GameBoard gameboard;
    private Scoreboard scoreboard;
    private Leaderboard leaderboard;

    private void trailGame() {
        Scanner scan = new Scanner(System.in);
        String name = scan.next();
        gameboard = new GameBoard(name);
        leaderboard = new Leaderboard();
        addKeyListener(new KeyHandler());
    }

    private class KeyHandler extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                case KeyEvent.VK_KP_LEFT:
                    gameboard.getPlayerDot().moveLeft();
                    break;
                case KeyEvent.VK_RIGHT:
                case KeyEvent.VK_KP_RIGHT:
                    gameboard.getPlayerDot().moveRight();
                    break;
                case KeyEvent.VK_UP:
                case KeyEvent.VK_KP_UP:
                    gameboard.getPlayerDot().moveUp();
                    break;
                case KeyEvent.VK_DOWN:
                case KeyEvent.VK_KP_DOWN:
                    gameboard.getPlayerDot().moveDown();
                    break;
                default:
                    break;
            }
        }
    }

    public void main(String[] args) {
        trailGame();
    }


}
