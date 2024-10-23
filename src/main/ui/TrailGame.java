package ui;

import model.Cell;
import model.GameBoard;
import model.Leaderboard;

import java.util.Scanner;

// adapted from TellerApp and SnakeApp

// represents the trail game

public class TrailGame {

    private static final int WIDTH = GameBoard.BOARD_COL * Cell.CELL_PIXLES;
    private static final int HEIGHT = GameBoard.BOARD_ROW * Cell.CELL_PIXLES;

    private GameBoard gameboard;
    private Scoreboard scoreboard;
    private Leaderboard leaderboard;
    private Scanner input;
    private Scanner playerNameScanner;

    // EFFECTS: runs the TrailGame application
    public TrailGame() {
        Boolean keepGoing = true;
        String command = null;
    

        playerNameScanner = new Scanner(System.in);
        
        System.out.print("Player Name (Please type enter after completion): ");
        String name = playerNameScanner.nextLine();
        gameboard = new GameBoard(name);

        leaderboard = new Leaderboard();

        while (keepGoing) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();
            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processInput(command);
            }

        }

    }
    // MODIFIES: this
    // EFFECTS: proccess the user input
    
    public void processInput(String command) {
        if (command.equals("view")) {
            System.out.println(gameboard.getScore().getScore());
        } else if (command.equals("add")) {
            leaderboard.addScore(gameboard.getScore());
            System.out.println("added score to leaderboard\n");
        } else if (command.equals("leaderboard")) {
            for (int i = 0; i < leaderboard.getSize(); i++) {
                String playName = leaderboard.getScoreIndex(i).getPlayerName();
                System.out.println(playName + " : " + leaderboard.getScoreIndex(i).getScore());
            }
        } else if (command.equals("color")) {
            System.out.println("current color is: " + gameboard.getPlayerDot().getColor());
            System.out.println("type change if you want to change colors");
            String change = input.next();
            if (change.equals("change")) {
                System.out.println("please type in the RGB values for you color one by one in order of R,G,B");
                int r = input.nextInt();
                int g = input.nextInt();
                int b = input.nextInt();
                gameboard.getPlayerDot().setColor(r, g, b);;
                System.out.println("color has been changed");
            }
        }
    }
    // EFFECTS: displays menu options to the user

    public void displayMenu() {
        System.out.println("\nHere are the controls for the game:");
        System.out.println("\tview -> displays your score");
        System.out.println("\tadd -> adds your current score to the leaderboard");
        System.out.println("\tleaderboard -> displays the leaderboard");
        System.out.print("\tcolor -> shows RGB values of current color ");
        System.out.print("and allows you to change the color of your dot\n");
        System.out.println("\tq -> quits the application");
        input = new Scanner(System.in);
    }


}
