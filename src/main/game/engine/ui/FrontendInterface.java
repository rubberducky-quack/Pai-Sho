package src.main.game.engine.ui;

import src.main.game.board.GameBoard;
import src.main.game.player.PlayerCenk;

/**
 * Defines interface for interacting with the src.main.game's frontend (UI).
 * Connects the UI implementation (e.g., ConsoleFrontEnd) with the backend logic.
 */

public interface FrontendInterface {

    // --- Methods for Backend to Get Info/Actions ---

    /**
     * Prompts the current player for their action (e.g., place, move)
     * and attempts to execute it using the UI's internal logic
     * (like MovementController).
     *
     * @param currentPlayer The player whose turn it is.
     * @return true if a valid src.main.game action (place/move) was attempted (even if it failed due to rules),
     *         false if the player chose an action that should end the src.main.game (like 'quit') or input was invalid action type.
     */
    boolean requestPlayerAction(PlayerCenk currentPlayer);


    // --- Methods for Backend to Control UI Display ---

    /**
     * Tells the UI to display the current state of the src.main.game board.
     * @param gameBoard The GameBoard to display.
     */
    void displayBoard(GameBoard gameBoard);
    /**
     * Tells the UI to display the current scores or harmony counts.
     */
    void displayScore();

    /**
     * Tells the UI to display information about the current player.
     * @param player The player to display.
     */
    void displayCurrentPlayerInfo(PlayerCenk player);

    /**
     * Tells the UI to display a general message (e.g., feedback, errors).
     * @param message The message to display.
     */
    void displayMessage(String message);

    /**
     * Tells the UI to display the src.main.game over message.
     * @param message The final src.main.game result message.
     */
    void displayGameOver(String message);
}