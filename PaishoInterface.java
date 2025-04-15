import game_board_movement.GameBoard;
import game_board_movement.Position;
import player_package.Player;

public interface PaishoInterface {
    /**
     * Returns the primary player or the current player.
     * Depending on your game you might have one "main" player (human vs. AI)
     * or multiple players. Adjust the contract as needed.
     */
    Player getCurrentPlayer();

    /**
     * Returns the game board currently in play.
     */
    GameBoard getGameBoard();

    /**
     * Starts the game, including initialization of all components,
     * and enters the main game loop.
     */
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
}
