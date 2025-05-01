package game.engine.game_loop;

import game.board.GameBoard;
import game.board.Position;
import game.pieces.AbstractStone;
import game.pieces.StandardStone;
import game.player.PlayerCenk;
import game.engine.ui.FrontendInterface;
import game.ruleset.harmony_check.HarmonyChecker;
import game.ruleset.harmony_check.WinCheck;
import game.ruleset.harmony_check.HarmonyController;

import java.util.Scanner;

public class GameLoopControllerVanessa {
    private final PlayerCenk player1;
    private final PlayerCenk player2;
    private PlayerCenk currentPlayer;
    private final GameBoard gameBoard;
    private final int harmonyWinCondition;
    private boolean gameRunning;
    private int turnCounter;
    private final FrontendInterface frontend;

    // FIXME: may need to del p1 p2 harmony win condition
    public GameLoopControllerVanessa() {
        this.player1 = new PlayerCenk("hallo", "blau");
        this.player2 = new PlayerCenk("hallo2", "rot");
        this.gameBoard = new GameBoard(); // Initialize board with custom dimensions
        this.harmonyWinCondition = new HarmonyChecker().getHarmonyWinCondition();
        this.currentPlayer = player1;
        this.gameRunning = false;
        this.turnCounter = 0;
        this.frontend = frontend;
    }

    public void startGame() {
        // frontend.displayMessage(log("Game starts now!")); fixme later maybe like that or in current way to signal starting game xxx frontend.displayMessage("Game starts now!");


        log("Game starts now!");
        gameRunning = true;
        turnCounter = 1; // currPl/player 1's first turn

        Scanner scanner = new Scanner(System.in);

        while (gameRunning) {
            // --- Display the current game state ---
            frontend.displayBoard(this.gameBoard);
            // Player's harmony count
            frontend.displayScore();
            frontend.displayCurrentPlayerInfo(currentPlayer);
            frontend.displayMessage("Turn " + turnCounter + ": Player " + currentPlayer.getPlayername() + "'s move!");

            // --- Handle the player's move ---
            boolean actionAttempted = frontend.requestPlayerAction(currentPlayer);
            if (!actionAttempted) {
                log("Player " + currentPlayer.getPlayername() + " requested to quit.");
                gameRunning = false;
                break;
            }

            // Check Game State after each turn/ move
            // TODO check on everything regarding harmony logic

            // TODO: Ensure WinCheck class is updated to use PlayerCenk
            boolean playerWon = false;
            try {

                // playerWon = WinCheck.checkWin(gameBoard, currentPlayer);
            } catch (Exception e) {
                // This catch block is temporary until WinCheck is implemented properly
                System.err.println("Warning: WinCheck execution failed or is not ready. " + e.getMessage());
                playerWon = false; // Assume no win if check fails
            }

            if (playerWon) {
                // TODO implement harmony tracker/ count / FIXME find it
                frontend.displayMessage(currentPlayer.getPlayername() + " meditates deeply and wins the game!" /* + harmonies */ + " harmpnoes!");
                frontend.displayBoard(this.gameBoard);
                frontend.displayGameOver(currentPlayer.getPlayername() + " wins the game!");
                gameRunning = false;
            } else if (turnCounter >= 100) {
                frontend.displayMessage("It's a tie...! Been too many turns without a winner.");
                frontend.displayGameOver("It's a tie...! Been too many turns without a winner."); // TODO later more precise message
                gameRunning = false;
            } else {
                // if no win, advance turn
                advanceTurn();
                turnCounter++;
                /* auto complete TODO check if there's some usefull stuff here
                frontend.displayBoard(this.gameBoard);
                frontend.displayCurrentPlayerInfo(currentPlayer);
                frontend.displayMessage("Turn " + turnCounter + ": Player " + currentPlayer.getPlayername() + "'s move!");
                frontend.displayScore();
                // frontend.displayMessage("Turn " + turnCounter + ": Player " + currentPlayer.getPlayername() + "'s move!"); // FIXME later remove this
                // frontend.displayScore(); // FIXME later remove this
                // frontend.displayCurrentPlayerInfo(currentPlayer); // FIXME later remove this
                // frontend.displayMessage("Turn " + turnCounter + ": Player " + currentPlayer.getPlayername() + "'s move!"); // FIXME later remove this
                */
            }
        } // End while(gameRunning)
        frontend.displayMessage("Game sequence ends here.");
    }

    private void advanceTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        frontend.displayMessage("Turn " + turnCounter + ": Player " + currentPlayer.getPlayername() + "'s move!");
    }

    /** Recalculates and updates harmony counts for both players. */
    private void updateHarmonyCounts() {
        int p1Harmonies = HarmonyChecker.calculateTotalHarmoniesForPlayer(gameBoard, player1);
        player1.setHarmonyCount(p1Harmonies);
        int p2Harmonies = HarmonyChecker.calculateTotalHarmoniesForPlayer(gameBoard, player2);
        player2.setHarmonyCount(p2Harmonies);
        // ui.displayScore(); // Display updated score immediately (optional)
    }

    /*
    int harmonies = gameBoard.calculateHarmonies(currentPlayer); // FIXME here is harmonies int, TODO redo the logic/implementation
            currentPlayer.setHarmonyCount(harmonies);

     */


            /*
            log("Current player: " + currentPlayer.getName());
            gameBoard.printBoard();  // Print the current board state*/


/*
            if (harmonies >= harmonyWinCondition) {
                log(currentPlayer.getName() + " wins with " + harmonies + " harmonies!");
                gameRunning = false;
            } else {
                playerMove(scanner);  // Handle the player's move
                turnCounter++;

                if (turnCounter > 100) {
                    log("It's a tie...! Been too many turns already without a winner.");
                    gameRunning = false;
                } else {
                    advanceTurn();
                }
            }
        }
        log("Game over... Maybe next time!");
    }

    private void playerMove(Scanner scanner) {
        System.out.println("Enter your move (row and column) for " + currentPlayer.getName() + ": ");
        int row = scanner.nextInt();
        int col = scanner.nextInt();

        // Convert the coordinates into a Position object
        Position position = new Position(col, row);

        // Check if the move is valid and if the tile is playable
        if (gameBoard.isValidPosition(position) && gameBoard.isPlayable(position)) {
            // Place the stone manually on the board
            AbstractStone stone = new StandardStone(currentPlayer);  // Assuming StandardStone implements StoneInterface
            gameBoard.getTile(position).setStone(stone);
            log(currentPlayer.getPlayername() + " placed a stone at (" + row + ", " + col + ")");
        } else {
            log("Invalid move! Try again.");
            playerMove(scanner);  // Recursively prompt for a valid move
        }
    }


*/
    private void log(String message) {
        System.out.println(message);
    }

}
