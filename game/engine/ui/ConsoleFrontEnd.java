package game.engine.ui;

import game.board.GameBoard;
import game.board.Position;
import game.engine.game_loop.turns.MovementController;
import game.pieces.AbstractStone;
import game.ruleset.harmony_check.WinCheck;
import game.ruleset.harmony_check.RuleSet;


import game.player.PlayerCenk;
import java.util.List;
import java.util.InputMismatchException; // handling input exceptions
import java.util.Scanner;


public class ConsoleFrontEnd implements FrontendInterface{

    /** NOTE TO SELF:
     *  implement/ reuse a check for current gamestate
     *  implement a printScore() method a bit like tetris scoreboard
     *  implement a printGameBoard() method visually showing the gameboard, with predef. symbls iirc:
     *  #-unplayable
     *  .-unoccupied
     *  1-player1 occupies this tile
     *  2-player2 occupies this tile
     */
    private final GameBoard gameBoard;
    private final MovementController movementController;
    private final PlayerCenk player1;
    private final PlayerCenk player2;
    private PlayerCenk currentPlayer;
    private final Scanner scanner;
    private boolean gameRunning; // xxx conrolling game loop

    // Constants for board display
    private static final String UNPLAYABLE = " # "; // Add padding for alignment
    private static final String UNOCCUPIED = " . ";
    private static final String P1_STONE_FORMAT = "[%d]"; // player 1 [1]
    private static final String P2_STONE_FORMAT = "(%d)"; // player 2 (2)
    private static final String UNDEFINED = " ? ";


    public ConsoleFrontEnd(GameBoard gameBoard, PlayerCenk player1, PlayerCenk player2, Scanner scanner) {
        this.gameBoard = gameBoard;
        this.player1 = player1;
        this.player2 = player2;
        this.scanner = scanner;
        this.movementController = new MovementController();
        this.currentPlayer = player1;
        this.gameRunning = false; // Game doesn`t start automatically || FIXME just fo test purpose will be deleted later
    }

    @Override
    public GameBoard getGameBoard() {
        return gameBoard;
    }
    @Override
    public PlayerCenk getCurrentPlayer() {
        return currentPlayer;
    }
    @Override
    public void advanceTurn() {
        currentPlayer = currentPlayer.equals(player1) ? player2 : player1;
        System.out.println("\n--- Turn passes to " + currentPlayer.getPlayername()+ " ---");
    }

    @Override
    public void displayPlayer(PlayerCenk player) {
        if (player != null) {
            System.out.println(player);
        } else {
            System.out.println("No player selected.");
        }
    }

    @Override
    public void printScore() {
        System.out.println("scoreboare");
        System.out.println(player1.getPlayername() + "[id " + player1.getID() + "]: " + player1.getHarmonyCount() + " harmonies");
        System.out.println(player2.getPlayername() + "(id " + player2.getID() + "): " + player2.getHarmonyCount() + " harmonies");
        // expand later
        System.out.println("-----------");
    }

    /*
    @Override
    public void printGameboard(GameBoard board) {
        if (board == null) {
            System.out.println("No gameboard available.");
        } else {
            for (int y = 0; y < board.getHeight(); y++) {
                for (int x = 0; x < board.getWidth(); x++) {
                    GameBoard.Tile tile = board.getTile(new Position(x, y));
                    if (tile.isPlayable()) {
                        if (tile.isOccupied()) {
                            AbstractStone stone = tile.getStone();
                            if (stone.getOwner().equals(player1)) {}
                        }
                    }
                }
            }
        }
    }

     */

    public void printGameBoard(GameBoard board) {
        if (board == null) {
            System.err.println("No gameboard available.");
            return;
        }
        System.out.println("\n === Game Board (" + board.getWidth() + "x" + board.getHeight() + ") === ");

        // prints top header ("logical" x coordinates)
        System.out.println("   "); // indent for y labels
        for (int x = 0; x < board.getWidth(); x++) {
            int logicalX = x - GameBoard.CENTER_OFFSET;
            System.out.println(">" + logicalX + "<");
        }
        System.out.println();

        // Print top border
        System.out.print("   +");
        for (int x = 0; x < board.getWidth(); x++) {
            System.out.print("---");
        }
        System.out.println("+");

        // print rows from top (highest logicalY) down to bottom
        for (int y = board.getHeight() - 1; y >= 0; y--) { // check if -1 is needed FIXME -1 is bcs array logic
            int logicalY = y - GameBoard.CENTER_OFFSET;
            System.out.print(" | " + logicalY + " | ");

            for (int x = 0; x < board.getWidth(); x++) {
                GameBoard.Tile tile = board.getTile(x, y);
                if (!tile.isPlayable()) {
                    System.out.print(UNPLAYABLE);
                } else {
                    AbstractStone stone = tile.getStone();
                    if (stone == null) {
                        System.out.println(UNOCCUPIED);
                    } else {
                        PlayerCenk owner = stone.getOwner();
                        if (owner == null) {
                            System.out.println(UNDEFINED); // just for compl/ test purpose
                        } else if (owner.equals(player1)) {
                            // player 1 id for symbols
                            System.out.printf(P1_STONE_FORMAT, owner.getID());
                        } else if (owner.equals(player2)) {
                            // player 2 symbol
                            System.out.printf(P2_STONE_FORMAT, owner.getID());
                        } else {
                            System.out.print(UNDEFINED);
                        }
                    }
                }
            }
            System.out.println("|" + logicalY + "|"); // end of row marker + logicalY
        }

        // Print bottom border
        System.out.print("   +");
        for (int x = 0; x < board.getWidth(); x++) {
            System.out.print("---");
        }
        System.out.println("+");

        // Print bottom header (Logical X coordinates again for reference)
        System.out.print("    "); // Indent for Y labels
        for (int x = 0; x < board.getWidth(); x++) {
            int logicalX = x - GameBoard.CENTER_OFFSET;
            System.out.printf("%3d", logicalX); // Print logical X, formatted to 3 spaces
        }
        System.out.println("\n");

        System.out.println("Legend: " + UNPLAYABLE.trim() + "=Non-Playable, " +
                UNOCCUPIED.trim() + "=Empty, " +
                String.format(P1_STONE_FORMAT, player1.getID()).trim() + "=" + player1.getPlayername() + ", " +
                String.format(P2_STONE_FORMAT, player2.getID()).trim() + "=" + player2.getPlayername() + ", " +
                UNDEFINED.trim() + "=Unknown");
        System.out.println();
    }
}