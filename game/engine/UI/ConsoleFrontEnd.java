package game.engine.UI;

import game.board.GameBoard;
import game.board.Position;
import game.engine.MovementController;
import game.pieces.StoneInterface;
import game.player.Player;

import java.util.Scanner;


public class ConsoleFrontEnd implements PaishoInterface{
    /**
     * @return
     */
    @Override
    public Player getCurrentPlayer() {
        return null;
    }

    /**
     * @return
     */
    @Override
    public GameBoard getGameBoard() {
        return null;
    }

    /**
     *
     */
    @Override
    public void startGame() {

    }

    /**
     * @param start       The starting position of the stone.
     * @param destination The target position for the stone.
     * @param player      The player making the move.
     * @return
     */
    @Override
    public boolean makeMove(Position start, Position destination, Player player) {
        return false;
    }

    /**
     *
     */
    @Override
    public void resetGame() {

    }

    private final GameBoard gameBoard;
    private final MovementController movementController;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private final Scanner scanner;

    public ConsoleFrontEnd() {
        // Initialize Core Elements
        gameBoard = new GameBoard(); // 17x17 size
        movementController = new MovementController();
        scanner = new Scanner(System.in);

        // Create Players (Example: IDs 1 and 2)
        // TODO: Replace with actual Player creation, NOT assigned yet
        // TODO: maybe change to firstPlayer / secondPlayer later
        player1 = new Player(1, "Player 1");
        player2 = new Player(2, "Player 2");

        // Set starting player
        currentPlayer = player1;

        // Setup initial board state
        setupInitialBoard();
    }

    private void setupInitialBoard() {
        // --- TEST BUILD RIGHT NOW ---
        System.out.println("Initializing board...");

        // Example
        try {


        } catch (Exception e) {
            System.err.println("Error durring initial board setup: " + e.getMessage());
            e.printStackTrace();
            // consider exiting
        }
        System.out.println("Initial board setup complete");
    }
    /**
     *
     */
    private void placeStoneWithUpdate(Position position, StoneInterface stone) {
        if (gameBoard.placeStone(position, stone)) {
            // if board placement was successful, also tell the stone its position
            stone.moveStone(position);
        }
        // Error messages handled within gameBoard.placeStone
    }

}