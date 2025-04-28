package game.engine.ui;

import game.board.GameBoard;
import game.board.Position;
import game.engine.game_loop.turns.MovementController;
import game.pieces.StoneInterface;
import game.player.Player;
import game.engine.game_loop.GameLoopControllerVanessa;
import java.util.InputMismatchException; // handling input exceptions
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
    // private final MovementController movementController;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer; // check with xxx if turnmanager is possible
    private final Scanner scanner;

    private static final char UNPLAYABLE = '#';
    private static final char UNOCCUPIED = '.';
    private static final char PLAYER1 = '1';
    private static final char PLAYER2 = '2';
    private static final char UNDEFINED = '?'; // for DEBUG

    // Constructor for ConsoleFrontEnd

    public ConsoleFrontEnd() {
        this.gameBoard = new GameBoard();
        this.scanner = new Scanner(System.in);
        this.player1 = new Player(1, "Player1");
        this.player2 = new Player(2, "Player2");
        this.currentPlayer = player1;
    }

    @Override
    public Player getCurrentPlayer() { // xxx
        return currentPlayer;
    }

    // need vanessa's nextTurn()
    @Override
    public void advanceTurn() {
        GameLoopControllerVanessa nextTurn = new GameLoopControllerVanessa();
        nextTurn.advanceTurn;
        currentPlayer = currentPlayer.equals(player1) ? player2 : player1;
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
        // gameloop connection
        GameLoopControllerVanessa gameController = new GameLoopControllerVanessa();
        gameController.startGame();
        displayBoard(); // Initialboard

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


}