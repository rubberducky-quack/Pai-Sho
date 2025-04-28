package game.engine.ui; // TODO maybe create ui package (?)

import game.board.GameBoard;
import game.board.Position;
import game.player.Player;

/**
 * ui to connect front with/ to backend
 */
public interface PaishoInterface {

    Player getCurrentPlayer();


    GameBoard getGameBoard();


    void startGame();

    /**
     * Executes a move for a given player.
     *
     * @param start       The starting position of the stone.
     * @param destination The target position for the stone.
     * @param player      The player making the move.
     * @return true if the move was executed successfully; false otherwise.
     */
    boolean makeMove(Position start, Position destination, Player player);

    /**
     * Optionally, a method to reset or end the game could be added.
     */
    void resetGame();
    void displayBoard();
    void displayPlayerStats(Object gameState); // not sure if it was gamestate/ where it curr is
}
