package src.main.game.engine.ui;

import src.main.game.board.GameBoard;
import src.main.game.board.Position;
import src.main.game.player.PlayerCenk;

/**
 * Defines interface for interacting with the game's frontend (UI).
 * Connects the UI implementation with the backend logic via callback pattern.
 */
public interface FrontendInterface {

    // --- Player Action Data Classes ---
    
    class PlayerActionRequest {
        public enum ActionType { PLACE, MOVE, SHOW_STONES, QUIT }
        
        private final ActionType actionType;
        private final Position startPosition;
        private final Position endPosition;
        
        private PlayerActionRequest(ActionType actionType, Position startPosition, Position endPosition) {
            this.actionType = actionType;
            this.startPosition = startPosition;
            this.endPosition = endPosition;
        }
        
        public static PlayerActionRequest place(Position position) {
            return new PlayerActionRequest(ActionType.PLACE, null, position);
        }
        
        public static PlayerActionRequest move(Position start, Position end) {
            return new PlayerActionRequest(ActionType.MOVE, start, end);
        }
        
        public static PlayerActionRequest showStones() {
            return new PlayerActionRequest(ActionType.SHOW_STONES, null, null);
        }
        
        public static PlayerActionRequest quit() {
            return new PlayerActionRequest(ActionType.QUIT, null, null);
        }
        
        // Getters
        public ActionType getActionType() { return actionType; }
        public Position getStartPosition() { return startPosition; }
        public Position getEndPosition() { return endPosition; }
    }
    
    // --- Backend Callback Interface ---
    
    interface BackendCallback {
        boolean executePlace(PlayerCenk player, Position position);
        boolean executeMove(PlayerCenk player, Position start, Position end);
        // Board initialization is now completely backend responsibility
        // No board-related methods in callback - backend handles it internally
    }
    
    // --- Frontend Methods ---
    
    /**
     * Requests player action and returns the action data.
     * Backend should handle the actual execution.
     */
    PlayerActionRequest requestPlayerAction(PlayerCenk currentPlayer);
    
    /**
     * Sets the backend callback for executing game logic
     */
    void setBackendCallback(BackendCallback callback);
    
    // --- Display Methods ---
    void displayBoard(GameBoard gameBoard);
    void displayScore();
    void displayCurrentPlayerInfo(PlayerCenk player);
    void displayMessage(String message);
    void displayGameOver(String message);
}