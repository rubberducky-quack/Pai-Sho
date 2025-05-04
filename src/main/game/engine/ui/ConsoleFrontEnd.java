package src.main.game.engine.ui;

import src.main.game.board.GameBoard;
import src.main.game.board.Position;
import src.main.game.engine.game_loop.turns.MovementController;
import src.main.game.pieces.AbstractStone;
import src.main.game.player.PlayerCenk;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;



public class ConsoleFrontEnd implements FrontendInterface {

    private final GameBoard gameBoard;
    private MovementController movementController;
    private final PlayerCenk player1;
    private final PlayerCenk player2;
    private final Scanner scanner;

    // Constants for board display
    private static final String UNPLAYABLE = " # ";
    private static final String UNOCCUPIED = " . ";
    private static final String P1_STONE_FORMAT = "[%d]";
    private static final String P2_STONE_FORMAT = "(%d)";
    private static final String UNDEFINED = " ? ";


    public ConsoleFrontEnd(GameBoard gameBoard, PlayerCenk player1, PlayerCenk player2, Scanner scanner) {
        this.gameBoard = gameBoard;
        this.player1 = player1;
        this.player2 = player2;
        this.scanner = scanner;
        this.movementController = new MovementController();
    }

    // --- Interface Implementation ---

    @Override
    public boolean requestPlayerAction(PlayerCenk currentPlayer) {
        boolean validInputAction = false;
        boolean turnCompleted = false; // Tracks if a place/move was successfully executed

        while (!validInputAction) {
            String action = promptForAction(); // Get "place", "move", "stones", "quit"

            switch (action.toLowerCase()) {
                case "place":
                    turnCompleted = handlePlaceAction(currentPlayer);
                    validInputAction = true; // A valid action *type* was entered
                    break;
                case "move":
                    turnCompleted = handleMoveAction(currentPlayer);
                    validInputAction = true; // A valid action *type* was entered
                    break;
                case "stones":
                    displayPlayerStones(currentPlayer);
                    // This action doesn't count as a turn, loop again for place/move/quit
                    validInputAction = false; // Stay in loop
                    break;
                case "quit":
                    displayMessage("Player requested to quit.");
                    return false; // Signal to backend that player wants to stop
                default:
                    displayMessage("Invalid action keyword. Please enter 'place', 'move', 'stones', or 'quit'.");
                    validInputAction = false; // Stay in loop
                    break;
            }

            if (validInputAction && !turnCompleted) {
                displayMessage("Action failed (e.g., invalid position, occupied tile). Please try again.");
                // processed a valid action type, which failed. Reset to allow retrying place/move.
                validInputAction = false; // Force loop to repeat to get a *successful* place/move or quit
            }
        }
        // exiting loop means either move or place was successful
        return true; // Signals backend that a src.main.game-turn-action was completed
    }


    @Override
    public void displayBoard(GameBoard board) {
        // Use the existing printGameBoard logic, just rename the call if needed
        printGameBoardInternal(board);
    }

    @Override
    public void displayScore() {
        System.out.println("\n--- Scoreboard ---");
        System.out.println(player1.getPlayername() + " (ID " + player1.getID() + "): " + player1.getHarmonyCount() + " Harmonies");
        System.out.println(player2.getPlayername() + " (ID " + player2.getID() + "): " + player2.getHarmonyCount() + " Harmonies");
        System.out.println("------------------");
    }

    @Override
    public void displayCurrentPlayerInfo(PlayerCenk player) {
        if (player != null) {
            // Just displaying basic info, detailed stones shown via 'stones' command
            System.out.println("Current Player: " + player.getPlayername() + " (ID: " + player.getID() + ", Color: " + player.getColor() + ")");
        } else {
            System.out.println("Player information unavailable.");
        }
    }

    @Override
    public void displayMessage(String message) {
        System.out.println(">>> " + message);
    }

    @Override
    public void displayGameOver(String message) {
        System.out.println("\n!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        System.out.println("          GAME OVER");
        System.out.println("  " + message);
        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }


    // --- Internal Helper Methods ---


    private void printGameBoardInternal(GameBoard board) {
        if (board == null) {
            System.err.println("Cannot print null src.main.game board.");
            return;
        }
        System.out.println("\n=== Game Board (" + board.getWidth() + "x" + board.getHeight() + ") ===");

        // Print top header (Logical X coordinates)
        System.out.print("    "); // Indent for Y labels
        for (int x = 0; x < board.getWidth(); x++) {
            int logicalX = x - GameBoard.CENTER_OFFSET;
            System.out.printf("%3d", logicalX);
        }
        System.out.println();

        // Print top border
        System.out.print("   +");
        for (int x = 0; x < board.getWidth(); x++) System.out.print("---");
        System.out.println("+");

        // Print rows from top (highest logical Y) down to bottom
        for (int y = board.getHeight() - 1; y >= 0; y--) {
            int logicalY = y - GameBoard.CENTER_OFFSET;
            System.out.printf("%3d|", logicalY); // Print logical Y coordinate

            for (int x = 0; x < board.getWidth(); x++) {
                GameBoard.Tile tile = board.getTile(x, y);
                if (!tile.isPlayable()) {
                    System.out.print(UNPLAYABLE);
                } else {
                    AbstractStone stone = tile.getStone();
                    if (stone == null) {
                        System.out.print(UNOCCUPIED);
                    } else {
                        PlayerCenk owner = stone.getOwner();
                        if (owner == null) {
                            System.out.print(UNDEFINED);
                        } else if (owner.equals(player1)) {
                            System.out.printf(P1_STONE_FORMAT, owner.getID());
                        } else if (owner.equals(player2)) {
                            System.out.printf(P2_STONE_FORMAT, owner.getID());
                        } else {
                            System.out.print(UNDEFINED);
                        }
                    }
                }
            }
            System.out.println("|" + logicalY);
        }

        // Print bottom border
        System.out.print("   +");
        for (int x = 0; x < board.getWidth(); x++) System.out.print("---");
        System.out.println("+");

        // Print bottom header (Logical X coordinates again for reference)
        System.out.print("    ");
        for (int x = 0; x < board.getWidth(); x++) {
            int logicalX = x - GameBoard.CENTER_OFFSET;
            System.out.printf("%3d", logicalX);
        }
        System.out.println("\n");

        System.out.println("Legend: " + UNPLAYABLE.trim() + "=Non-Playable, " +
                UNOCCUPIED.trim() + "=Empty, " +
                String.format(P1_STONE_FORMAT, player1.getID()).trim() + "=" + player1.getPlayername() + ", " +
                String.format(P2_STONE_FORMAT, player2.getID()).trim() + "=" + player2.getPlayername() + ", " +
                UNDEFINED.trim() + "=Unknown");
        System.out.println();
    }


    /** Placeholder to setup the board shape (e.g., make non-corner tiles unplayable) */
    public void initializeBoardShape() {
        displayMessage("Initializing board shape...");
       // int radiusSquared = (GameBoard.BOARD_WIDTH / 2) * (GameBoard.BOARD_WIDTH / 2) + 2;
        int radiusSquared = (2 * 3 * 13) + 1 ; // = 79, changed to 79 to reflect excel prototype and written as "Primfaktorzerlegung" (+1 but still) just for fun :D
        for (int x = 0; x < gameBoard.getWidth(); x++) {
            for (int y = 0; y < gameBoard.getHeight(); y++) {
                int logicalX = x - GameBoard.CENTER_OFFSET;
                int logicalY = y - GameBoard.CENTER_OFFSET;
                if (logicalX * logicalX + logicalY * logicalY > radiusSquared) {
                    gameBoard.getTile(x,y).setPlayable(false);
                }
            }
        }
    }

    private String promptForAction() {
        System.out.print("Enter action (place / move / stones / quit): ");
        return scanner.nextLine().trim().toLowerCase(); // Normalize input
    }

    private Position promptForPosition(String promptMessage) {
        Position position = null;
        while (position == null) {
            System.out.print(promptMessage + " (enter logical x y, e.g., '0 8'): ");
            try {
                String line = scanner.nextLine().trim();
                String[] parts = line.split("\\s+"); // Matches one or more whitespace characters (spaces, tabs, line breaks).
                if (parts.length != 2) {
                    throw new InputMismatchException("Expected two numbers separated by space.");
                }
                int logicalX = Integer.parseInt(parts[0]);
                int logicalY = Integer.parseInt(parts[1]);

                if (!gameBoard.isValidLogicalPosition(logicalX, logicalY)) {
                    System.err.println("Error: Logical coordinates (" + logicalX + ", " + logicalY + ") are outside the board bounds [-"+GameBoard.CENTER_OFFSET+"..+"+GameBoard.CENTER_OFFSET+"].");
                    continue;
                }

                int arrayX = logicalX + GameBoard.CENTER_OFFSET;
                int arrayY = logicalY + GameBoard.CENTER_OFFSET;
                position = Position.fromArrayIndex(arrayX, arrayY);

            } catch (NumberFormatException e) {
                System.err.println("Invalid input: Please enter numbers only for coordinates.");
            } catch (InputMismatchException e) {
                System.err.println("Invalid input format: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An error occurred during input: " + e.getMessage());
            }
        }
        return position;
    }

    private boolean handlePlaceAction(PlayerCenk currentPlayer) {
        AbstractStone stoneToPlace = currentPlayer.getFirstUnplacedStone();
        if (stoneToPlace == null) {
            displayMessage("No unplaced stones left."); return false; }
        displayMessage("Placing stone: " + stoneToPlace.getName());
        Position targetPosition = promptForPosition("Enter target position");
        // Use the correct player method
        boolean success = currentPlayer.placeStoneOnBoard(stoneToPlace, targetPosition, gameBoard);
        // Error messages handled within placeStoneOnBoard/GameBoard
        return success;
    }

    private boolean handleMoveAction(PlayerCenk currentPlayer) {
        Position startPosition = promptForPosition("Enter start position");
        Position endPosition = promptForPosition("Enter end position");
        // Use the correct player method, passing the controller instance
        boolean success = currentPlayer.moveStoneWithController(startPosition, endPosition, gameBoard, this.movementController);
        // Error messages handled within moveStoneWithController/MovementController
        return success;
    }

    private void displayPlayerStones(PlayerCenk player) {
        System.out.println("\n--- Stones for " + player.getPlayername() + " ---");
        List<AbstractStone> stones = player.getStones();
        if (stones.isEmpty()) {
            System.out.println("No stones available.");
        } else {
            int unplacedCount = 0;
            for (AbstractStone stone : stones) {
                String status = stone.isPlacedOnBoard() ? "Placed at " + stone.getPosition() : "Unplaced";
                if (!stone.isPlacedOnBoard()) unplacedCount++;
                System.out.printf(" - %s (%s)\n", stone.getName(), status);
            }
            System.out.println("Total Unplaced: " + unplacedCount);
        }
        System.out.println("--------------------------");
    }
}