package game.engine.ui;

import game.board.GameBoard;
import game.board.Position;
import game.player.PlayerCenk;

public interface FrontendInterface {

    // --- Player Action Data Classes ---

    class PlayerActionRequest {

        public enum ActionType { PLACE, MOVE, STONES, QUIT }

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

        // todo This action can be implicit when the user types "stones"
        // public static PlayerActionRequest showStones() { ... }

        public static PlayerActionRequest quit() {
            return new PlayerActionRequest(ActionType.QUIT, null, null);
        }

        // Getters
        public ActionType getActionType() { return actionType; }
        public Position getStartPosition() { return startPosition; }
        public Position getEndPosition() { return endPosition; }
    }


    // --- Frontend Methods ---

    PlayerActionRequest requestPlayerAction(PlayerCenk currentPlayer);


    // --- Display Methods ---
    void displayBoard(GameBoard gameBoard);
    void displayScore();
    void displayCurrentPlayerInfo(PlayerCenk player);
    void displayMessage(String message);
    void displayGameOver(String message);
}