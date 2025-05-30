package src.main.game.engine.game_loop;

import src.main.game.board.GameBoard;
import src.main.game.engine.ui.ConsoleFrontEnd;
import src.main.game.engine.ui.FrontendInterface;
import src.main.game.player.PlayerCenk;
import src.main.game.ruleset.harmony_check.HarmonyChecker;
import src.main.game.ruleset.harmony_check.WinCheck;

import java.util.Scanner;

public class GameLoopController { // Renamed class
    private final PlayerCenk player1;
    private final PlayerCenk player2;
    private PlayerCenk currentPlayer;
    private final GameBoard gameBoard;
    private final int harmonyWinGoal;
    private boolean gameRunning;
    private int turnCounter;
    private final FrontendInterface frontend;
    private final Scanner scanner;

    /**
     * Parameterless constructor: Handles all src.main.game setup internally.
     */
    public GameLoopController() {
        // 1. Initialize Scanner for setup
        this.scanner = new Scanner(System.in); // Manage scanner here

        // 2. Setup Players Interactively
        System.out.println("==============================");
        System.out.println("    Pai Sho Game Setup");
        System.out.println("==============================");
        this.player1 = setupPlayerInternal(scanner, 1, null);
        this.player2 = setupPlayerInternal(scanner, 2, player1.getColor());

        // 3. Setup Game Rules
        this.harmonyWinGoal = getHarmonyGoalInternal(scanner);

        // 4. Create Game Objects
        this.gameBoard = new GameBoard();

        // 5. Create Frontend

        ConsoleFrontEnd consoleUI = new ConsoleFrontEnd(this.gameBoard, this.player1, this.player2, this.scanner);
        this.frontend = consoleUI; // Assign to interface field

        // 6. Initialize Board Shape via UI
        consoleUI.initializeBoardShape(); // Call method on concrete instance

        // 7. Initialize Game State
        this.currentPlayer = player1;
        this.gameRunning = false; // startGame will set it true
        this.turnCounter = 0;

        System.out.println("\nSetup Complete. Starting Game...");
    }

    /** Starts and manages the main src.main.game loop. */
    public void startGame() {
        if (gameRunning) {
            frontend.displayMessage("Warning: Game already running.");
            return;
        }
        frontend.displayMessage("Game starts now! Win by Line of 5 or " + harmonyWinGoal + " Harmonies.");
        gameRunning = true;
        turnCounter = 1;

        // Initial harmony calculation
        updateHarmonyCounts();

        while (gameRunning) {
            // --- Display Phase ---
            frontend.displayBoard(this.gameBoard);
            frontend.displayScore();
            frontend.displayCurrentPlayerInfo(currentPlayer);
            frontend.displayMessage("Turn " + turnCounter + ": " + currentPlayer.getPlayername() + "'s move.");

            // --- Action Phase ---
            boolean actionTaken = frontend.requestPlayerAction(currentPlayer);

            if (!actionTaken) { // Player quit
                frontend.displayMessage(currentPlayer.getPlayername() + " quit the src.main.game.");
                gameRunning = false;
                break;
            }

            // --- State Update & Check Phase ---
            updateHarmonyCounts(); // Recalculate after move

            boolean lineWin = WinCheck.checkLineWin(gameBoard, currentPlayer);
            boolean harmonyWin = currentPlayer.getHarmonyCount() >= harmonyWinGoal;
            // boolean circleWin = HarmonyChecker.checkHarmonyCircle(gameBoard, currentPlayer); // Optional

            String winMessage = null;
            if (lineWin) {
                winMessage = currentPlayer.getPlayername() + " wins by forming a line!";
            } else if (harmonyWin) {
                winMessage = currentPlayer.getPlayername() + " wins with " + currentPlayer.getHarmonyCount() + " harmonies (Goal: " + harmonyWinGoal + ")!";
                // } else if (circleWin) {
                //     winMessage = currentPlayer.getPlayername() + " wins by forming a Harmony Circle!";
            }

            if (winMessage != null) {
                frontend.displayBoard(this.gameBoard); // Show final board
                frontend.displayGameOver(winMessage);
                gameRunning = false;
            } else if (turnCounter >= 100) { // Tie condition
                frontend.displayBoard(this.gameBoard);
                frontend.displayGameOver("It's a tie! Max turns (100) reached.");
                gameRunning = false;
            } else {
                // Continue src.main.game
                advanceTurn();
                turnCounter++;
            }
        } // End while(gameRunning)

        frontend.displayMessage("Game sequence finished.");
        // Scanner is left open as it's System.in
    }

    /** Switches the current player. */
    private void advanceTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    /** Recalculates and updates harmony counts for both players. */
    private void updateHarmonyCounts() {
        // Use the renamed method from HarmonyChecker
        int p1Harmonies = HarmonyChecker.calculateCurrentSimpleHarmonies(gameBoard, player1);
        player1.setHarmonyCount(p1Harmonies);
        int p2Harmonies = HarmonyChecker.calculateCurrentSimpleHarmonies(gameBoard, player2);
        player2.setHarmonyCount(p2Harmonies);
    }

    // --- Helper methods for setup ---

    private PlayerCenk setupPlayerInternal(Scanner scanner, int playerNumber, String otherPlayerColor) {
        String name; String color = ""; boolean colorOk = false;
        System.out.println("\n--- Player " + playerNumber + " Setup ---");
        while(true){System.out.print("Enter name: "); name=scanner.nextLine().trim(); if(!name.isEmpty())break; System.out.println("Name empty.");}
        while(!colorOk){System.out.print("Enter color: "); color=scanner.nextLine().trim(); if(color.isEmpty()) System.out.println("Color empty."); else if(otherPlayerColor!=null&&color.equalsIgnoreCase(otherPlayerColor)) System.out.println("Color must be different."); else colorOk=true;}
        System.out.println("Player " + playerNumber + ": " + name + " (" + color + ")");
        return new PlayerCenk(name, color);
    }

    private int getHarmonyGoalInternal(Scanner scanner) {
        int goal = 0; System.out.println("\n--- Game Rules ---");
        while(goal<=0){ System.out.print("Harmonies to win? (e.g., 5): "); try{goal=Integer.parseInt(scanner.nextLine().trim()); if(goal<=0) System.out.println("Positive num needed."); } catch(NumberFormatException e){ System.out.println("Invalid number."); } }
        System.out.println("Harmony goal: " + goal);
        return goal;
    }

}