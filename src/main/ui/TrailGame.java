package ui;

import model.Cell;
import model.GameBoard;
import model.Leaderboard;
import persistence.JsonReader;
import persistence.JsonWriter;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

// adapted from TellerApp and SnakeApp

// represents the trail game

public class TrailGame {

    private static final int WIDTH = GameBoard.BOARD_COL * Cell.CELL_PIXLES;
    private static final int HEIGHT = GameBoard.BOARD_ROW * Cell.CELL_PIXLES;
    private static final String JSON_STORE = "./data/workroom.json";

    private GameBoard gameboard;
    private Scoreboard scoreboard;
    private Leaderboard leaderboard;
    private Scanner input;
    private Scanner playerNameScanner;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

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
            showScore();
        } else if (command.equals("add")) {
            addScore();
        } else if (command.equals("leaderboard")) {
            showLeaderboard();
        } else if (command.equals("color")) {
            colorSettings();
        } else if (command.equals("save current gameboard")) {
            saveGameBoard();
        } else if (command.equals("save leaderboard")) {
            saveLeaderboard();
        } else if (command.equals("load gameboard")) {
            loadGameBoard();
        } else if (command.equals("load leaderboard")) {
            loadLeaderboard();
        }
    }

    // EFFECTS: displays the player's current score
    public void showScore() {
        System.out.println(gameboard.getScore().getScore());
    }

    // MODIFIES: leaderboard
    // EFFECTS: adds player score to leaderboard
    public void addScore() {
        leaderboard.addScore(gameboard.getScore());
        System.out.println("added score to leaderboard\n");
    }

    // EFFECTS: displays the leaderboard in the format "playerName : score"
    public void showLeaderboard() {
        for (int i = 0; i < leaderboard.getSize(); i++) {
            String playName = leaderboard.getScoreIndex(i).getPlayerName();
            System.out.println(playName + " : " + leaderboard.getScoreIndex(i).getScore());
        }
    }

    // MODIFIES: this, playerDot
    // EFFECTS: displays current color and asks user whether they want to change colors,
    // if they do then change the color of playerDot
    public void colorSettings() {
        System.out.println("current color is: " + gameboard.getPlayerDot().getColor());
        System.out.println("type change if you want to change colors, otherwise type anything to return to menu");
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

    // EFFECTS: saves the gameBoard and leaderboard to file
    private void saveGameBoard() {
        try {
            jsonWriter.open();
            jsonWriter.write(gameboard);
            jsonWriter.close();
            System.out.println("Saved gameboard to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    private void saveLeaderboard() {
        try {
            jsonWriter.open();
            jsonWriter.writeLeaderboard(leaderboard);
            jsonWriter.close();
            System.out.println("Saved leaderboard to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads gameBoard from file
    private void loadGameBoard() {
        JsonReader gameBoardReader = new JsonReader("gameBoard.json");
        try {
            gameboard = gameBoardReader.readGameBoard();
            System.out.println("Loaded gameboard from " + "gameboard.json");
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + "gameboard.json");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads leaderboard from file
    private void loadLeaderboard() {
        JsonReader leaderboardReader = new JsonReader("leaderboard.json");
        try {
            leaderboard = leaderboardReader.readLeaderboard();
            System.out.println("Loaded leadrboard from " + "leaderboard.json");
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + "leaderboard.json");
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
        System.out.println("\tsave gameboard -> saves your current game to file");
        System.out.println("\tsave leaderboard -> saves current leaderboard to file");
        System.out.println("\tload leaderboard -> loads previous game from file");
        System.out.println("\tload gameboard -> loads previous leaderboard from file");
        System.out.println("\tq -> quits the application");
        input = new Scanner(System.in);
    }


}
