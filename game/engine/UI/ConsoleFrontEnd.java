package game.engine.UI;

import game.board.GameBoard;
import game.board.Position;
import game.engine.MovementController;
import game.pieces.StoneInterface;
import game.player.Player;
import game.engine.game_loop.GameLoopController;
import java.util.Scanner;


public class ConsoleFrontEnd implements PaishoInterface{

    /** NOTE TO SELF:
     *  implement/ reuse a check for current gamestate
     *  implement a printScoree() method a bit like tetris scoreboard
     *  implement a printGameBoard() method visually showing the gameboard, with predef. symbls iirc:
     *  #-unplayable
     *  .-unoccupied
     *  1-player1 occupies this tile
     *  2-player2 occupies this tile
     */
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
       // setupInitialBoard();
    }
/**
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
    }*/

    @Override
    public void displayPlayerStats(GameLoopController game) {
        System.out.println("=== Game Stats ===");
        for(Player p : game.getCurrentPlayer())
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