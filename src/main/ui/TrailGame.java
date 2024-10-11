package ui;

import model.Cell;
import model.GameBoard;
import model.Leaderboard;

import java.util.Scanner;

// import javax.swing.JFrame;

// import java.awt.event.KeyAdapter;
// import java.awt.event.KeyEvent;

// adapted from TellerApp and SnakeApp

//represents the trail game

public class TrailGame {

    private static final int WIDTH = GameBoard.BOARD_COL * Cell.CELL_PIXLES;
    private static final int HEIGHT = GameBoard.BOARD_ROW * Cell.CELL_PIXLES;

    private GameBoard gameboard;
    private Scoreboard scoreboard;
    private Leaderboard leaderboard;
    private Scanner input;
    private Scanner playerNameScanner;

    public TrailGame() {
        Boolean keepGoing = true;
        String command = null;
    

        playerNameScanner = new Scanner(System.in);
        
        System.out.print("Player Name (Please type enter after completion): ");
        String name = playerNameScanner.nextLine();
        gameboard = new GameBoard(name);

        leaderboard = new Leaderboard();

        while(keepGoing) {
            init();
            command = input.next();
            command = command.toLowerCase();
            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processInput(command);
            }

        }

        // addKeyListener(new KeyHandler());
    }

    public void processInput(String command) {
        if (command.equals("view")) {
            System.out.println(gameboard.getScore().getScore());
        } else if (command.equals("add")) {
            leaderboard.addScore(gameboard.getScore());
            System.out.println("added score to leaderboard\n");
        } else if (command.equals("leaderboard")) {
            for (int i = 0; i < leaderboard.getSize(); i++) {
                System.out.println(leaderboard.getScoreIndex(i).getPlayerName() + " : " + leaderboard.getScoreIndex(i).getScore());
            }
        } else if (command.equals("color")) {
            System.out.println("current color is: " + gameboard.getPlayerDot().getColor());
            System.out.println("type change if you want to change colors");
            String change = input.next();
            if (change.equals("change")) {
                System.out.println("please type in the RGB values for you color one by one in order of R,G,B");
                int R = input.nextInt();
                int G = input.nextInt();
                int B = input.nextInt();
                System.out.println(R);
                gameboard.getPlayerDot().setColor(R, G, B);;
                System.out.println("color has been changed");
            }
        }
    }

    public void init() {
        System.out.println("\nHere are the controls for the game:");
        System.out.println("\tview -> displays your score");
        System.out.println("\tadd -> adds your current score to the leaderboard");
        System.out.println("\tleaderboard -> displays the leaderboard");
        System.out.println("\tcolor -> shows RGB values of current color and allows you to change the color of your dot");
        System.out.println("\tq -> quits the application");
        input = new Scanner(System.in);
    }

    // private class KeyHandler extends KeyAdapter {
    //     @Override
    //     public void keyPressed(KeyEvent e) {
    //         switch (e.getKeyCode()) {
    //             case KeyEvent.VK_LEFT:
    //             case KeyEvent.VK_KP_LEFT:
    //                 gameboard.getPlayerDot().moveLeft();
    //                 break;
    //             case KeyEvent.VK_RIGHT:
    //             case KeyEvent.VK_KP_RIGHT:
    //                 gameboard.getPlayerDot().moveRight();
    //                 break;
    //             case KeyEvent.VK_UP:
    //             case KeyEvent.VK_KP_UP:
    //                 gameboard.getPlayerDot().moveUp();
    //                 break;
    //             case KeyEvent.VK_DOWN:
    //             case KeyEvent.VK_KP_DOWN:
    //                 gameboard.getPlayerDot().moveDown();
    //                 break;
    //             default:
    //                 break;
    //         }
    //     }
    // }


}
