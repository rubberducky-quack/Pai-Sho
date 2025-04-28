package game.engine.game_loop;
//assigned dev, pls look at game.engine.ui.ConsoleFrontEnd, for error messages regarding illegal moves
import game.pieces.StandardStone;
import game.player.Player;
import game.board.GameBoard;
import game.board.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
// XXX just a playground for now, will be replaced by game.engine.game_loop.GameLoopControllerVanessa
//  in the future to test the game loop and the game board
public class GameLoopController {
    private final GameBoard gameBoard;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private final Scanner scanner;

    // XXX thought process behind this is/will be init two players @somewhere,
    //  and then add them to a list of players, and then use that list to,
    //  updated currentPlayer to the next player in the list (maybe circular list?)
    List<Player> players = new ArrayList<Player>();
    <player> void addPlayer(player player) {
        // TODO player initiation
        //
    }

    /**
     * Constructs the game.engine.game_loop.GameLoopController.
     *
     * @param player1    First player (assumed to have chosen name and color)
     * @param player2    Second player (name entered; color assigned automatically)
     * @param boardWidth Width of the game board
     * @param boardHeight Height of the game board
     */
    public GameLoopController(Player player1, Player player2, int boardWidth, int boardHeight) {
        this.player1 = player1;
        this.player2 = player2;
        this.gameBoard = new GameBoard(boardWidth, boardHeight);
        this.currentPlayer = player1;  // starting turn; you may choose otherwise
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the main game loop.
     */
    public void startGame() {
        boolean gameRunning = true;

        System.out.println("Game started!");
        // Continue the loop until the game ends (via quit command or win condition).
        while (gameRunning) {
            displayBoard(); // (Optional) Display the current board state.
            System.out.println("\n" + currentPlayer.getName() + "'s turn.");
            System.out.println("Choose an option:");
            System.out.println("1. Place a new stone");
            System.out.println("2. Move an existing stone");
            System.out.println("3. Quit game");

            String input = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input; please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    handlePlaceStone();
                    break;
                case 2:
                    handleMoveStone();
                    break;
                case 3:
                    System.out.println("Exiting game.");
                    gameRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }

            // Switch turn if the game is still active.
            if (gameRunning) {
                switchTurn();
            }
        }
        scanner.close();
        System.out.println("Game over.");
    }

    /**
     * Handles the placement of a new stone on the board.
     */
    private void handlePlaceStone() {
        System.out.println("Enter X coordinate for stone placement:");
        int x = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter Y coordinate for stone placement:");
        int y = Integer.parseInt(scanner.nextLine());

        Position position = new Position(x, y);
        // Create a new stone for the current player.
        StandardStone newStone = new StandardStone(player1.getName(), player1.getColor());

        boolean placed = gameBoard.placeStone(position, newStone);
        if (placed) {
            System.out.println("Stone placed at (" + x + ", " + y + ").");
        } else {
            System.out.println("Failed to place stone. The position might be invalid or already occupied.");
        }
    }

    /**
     * Handles moving an existing stone on the board.
     */
    private void handleMoveStone() {
        System.out.println("Enter the X coordinate of the stone to move:");
        int startX = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter the Y coordinate of the stone to move:");
        int startY = Integer.parseInt(scanner.nextLine());
        Position start = new Position(startX, startY);

        System.out.println("Enter destination X coordinate:");
        int destX = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter destination Y coordinate:");
        int destY = Integer.parseInt(scanner.nextLine());
        Position goal = new Position(destX, destY);

        boolean moved = gameBoard.moveStone(start, goal, currentPlayer);
        if (moved) {
            System.out.println("Stone moved from (" + startX + ", " + startY + ") to (" + destX + ", " + destY + ").");
        } else {
            System.out.println("Move failed. Verify that the stone belongs to you and the path/move is valid.");
        }
    }

    /**
     * Switches the turn between the two players.
     */
    private void switchTurn() {
        currentPlayer = currentPlayer.equals(player1) ? player2 : player1;
    }

    /**
     * (Optional) Displays the current game board status.
     * You can implement this to show current stone positions.
     */
    private void displayBoard() {
        // For simplicity, print a placeholder.
        // You may iterate over board positions and print symbols for stones.
        System.out.println("Displaying current board state...");
        // Example: iterate over playable positions and show stone owner initials
    }

    /**
     * Main method to launch the game loop.
     */
    public static void main(String[] args) {
        // For demonstration, create players with hard-coded data.
        // In a full application, gather this input dynamically.
        Scanner inputScanner = new Scanner(System.in);

        // game.player.Player 1: dynamic input (name and color)
        System.out.print("game.player.Player 1, enter your name: ");
        String name1 = inputScanner.nextLine();
        System.out.print("game.player.Player 1, choose your color: ");
        String color1 = inputScanner.nextLine();
        Player player1 = new Player(name1, color1);

        // game.player.Player 2: dynamic input (name only; auto assign color)
        System.out.print("game.player.Player 2, enter your name: ");
        String name2 = inputScanner.nextLine();
        // Auto assign a color (or use your own logic to avoid conflicts)
        String color2 = "Blue";
        if (color1.equalsIgnoreCase("Blue")) {
            color2 = "Green";
        }
        Player player2 = new Player(name2, color2);

        // Initialize game loop with a board of size 10x10 (adjust as needed)
        GameLoopController gameController = new GameLoopController(player1, player2, 10, 10);
        gameController.startGame();
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }
}
