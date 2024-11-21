package ui;

import model.Cell;
import model.GameBoard;
import model.GameManager;
import model.Leaderboard;
import persistence.JsonReader;
import persistence.JsonWriter;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import org.json.JSONObject;

// adapted from TellerApp and SnakeApp

// represents the trail game

public class TrailGame {

    private static final int WIDTH = GameBoard.BOARD_COL * Cell.CELL_PIXLES;
    private static final int HEIGHT = GameBoard.BOARD_ROW * Cell.CELL_PIXLES;
    private static final String JSON_STORE_GM = "./data/gameboard.json";
    private static final String JSON_STORE_L = "./data/leaderboard.json";

    private GameManager gameManager;
    private Scoreboard scoreboard;
    private Leaderboard leaderboard;
    private Scanner input;
    private Scanner playerNameScanner;
    private JsonWriter gameManagerWriter; 
    private JsonWriter leaderboardWriter;
    private JsonReader gameManagerReader;
    private JsonReader leaderboardReader;


    // EFFECTS: runs the TrailGame application
    public TrailGame() {
        Boolean keepGoing = true;
        String command = null;
    
        gameManagerWriter = new JsonWriter(JSON_STORE_GM);
        gameManagerReader = new JsonReader(JSON_STORE_GM);

        leaderboardWriter = new JsonWriter(JSON_STORE_L);
        leaderboardReader = new JsonReader(JSON_STORE_L);

        playerNameScanner = new Scanner(System.in);
        
        System.out.print("Player Name (Please type enter after completion): ");
        String name = playerNameScanner.nextLine();
        gameManager = new GameManager(name);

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
        } else if (command.equals("sg")) {
            saveGameState();
        } else if (command.equals("sl")) {
            saveLeaderboard();
        } else if (command.equals("lg")) {
            loadGameState();
        } else if (command.equals("ll")) {
            loadLeaderboard();
        }
    }

    // EFFECTS: displays the player's current score
    public void showScore() {
        System.out.println(gameManager.getScore().getScoreNum());
    }

    // MODIFIES: leaderboard
    // EFFECTS: adds player score to leaderboard
    public void addScore() {
        leaderboard.addScore(gameManager.getScore());
        System.out.println("added score to leaderboard\n");
    }

    // EFFECTS: displays the leaderboard in the format "playerName : score"
    public void showLeaderboard() {
        for (int i = 0; i < leaderboard.getSize(); i++) {
            String playName = leaderboard.getScoreIndex(i).getPlayerName();
            System.out.println(playName + " : " + leaderboard.getScoreIndex(i).getScoreNum());
        }
    }

    // MODIFIES: this, playerDot
    // EFFECTS: displays current color and asks user whether they want to change colors,
    // if they do then change the color of playerDot
    public void colorSettings() {
        System.out.println("current color is: " + gameManager.getGameBoard().getPlayerDot().getColor());
        System.out.println("type change if you want to change colors, otherwise type anything to return to menu");
        String change = input.next();
        if (change.equals("change")) {
            System.out.println("please type in the RGB values for you color one by one in order of R,G,B");
            int r = input.nextInt();
            int g = input.nextInt();
            int b = input.nextInt();
            gameManager.getGameBoard().getPlayerDot().setColor(r, g, b);;
            System.out.println("color has been changed");
        }
    }

    // EFFECTS: saves the gameboard to file
    private void saveGameState() {
        try {
            gameManagerWriter.open();
            gameManagerWriter.write(gameManager);
            gameManagerWriter.close();
            System.out.println("Saved game state to " + JSON_STORE_GM);
        } catch (IOException e) {
            System.out.println("Error saving game state: " + JSON_STORE_GM);
        }
    }
    

    // EFFECTS: saves the leaderboard to file
    private void saveLeaderboard() {
        try {
            leaderboardWriter.open();
            leaderboardWriter.writeLeaderboard(leaderboard);
            leaderboardWriter.close();
            System.out.println("Saved leaderboard to " + JSON_STORE_L);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE_L);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads gameBoard from file
    private void loadGameState() {
        JsonReader reader = new JsonReader("./data/gameState.json");
        try {
            gameManager = reader.readGameManager();
            System.out.println("Game state loaded from " + JSON_STORE_L);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE_L);
        }
    }


    // MODIFIES: this
    // EFFECTS: loads leaderboard from file
    private void loadLeaderboard() {
        JsonReader leaderboardReader = new JsonReader(JSON_STORE_L);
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
        System.out.println("\tsg -> saves your current game to file");
        System.out.println("\tsl -> saves current leaderboard to file");
        System.out.println("\tlg -> loads previous game from file");
        System.out.println("\tll -> loads previous leaderboard from file");
        System.out.println("\tq -> quits the application");
        input = new Scanner(System.in);
    }


}
