package game.engine.ui;

import game.board.GameBoard;
import game.board.Position;
import game.player.PlayerCenk;

public interface FrontendInterface {

    // --- Player Action Data Classes ---

    class PlayerActionRequest {

        public enum ActionType { PLACE, MOVE, STONES, QUIT }

        private final ActionType actionType;
        private final int stoneIndex;
        private final Position startPosition;
        private final Position endPosition;

        private PlayerActionRequest(ActionType actionType, int stoneIndex, Position startPosition, Position endPosition) {
            this.actionType = actionType;
            this.stoneIndex = stoneIndex;
            this.startPosition = startPosition;
            this.endPosition = endPosition;
        }

        public static PlayerActionRequest place(int stoneIndex, Position position) {
            return new PlayerActionRequest(ActionType.PLACE, stoneIndex,null, position);
        }

        public static PlayerActionRequest move(Position start, Position end) {
            return new PlayerActionRequest(ActionType.MOVE, -1, start, end);
        }

        public static PlayerActionRequest showStones() {
            return new PlayerActionRequest(ActionType.STONES, -1, null, null);
        }

        public static PlayerActionRequest quit() {
            return new PlayerActionRequest(ActionType.QUIT, -1,null, null);
        }

        // Getters
        public ActionType getActionType() { return actionType; }
        public int getStoneIndex() { return stoneIndex; }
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