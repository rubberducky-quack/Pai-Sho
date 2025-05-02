package src.main.game.ruleset.harmony_check;
import src.main.game.board.GameBoard;
import src.main.game.board.Position;
import src.main.game.player.PlayerCenk;

public class RuleSet {

        /**
         * Validates if a move from start to destination is legal (simple rule: one tile in horizontal/vertical direction).
         */
        public static boolean isValidMove(GameBoard board, Position start, Position destination, PlayerCenk player) {
            if (!board.isValidPosition(start) || !board.isValidPosition(destination)) return false;

            int dx = Math.abs(destination.getX() - start.getX());
            int dy = Math.abs(destination.getY() - start.getY());

            // Allow move only by 1 field, not diagonal
            return (dx + dy == 1); // one tile move in only one direction
        }

        /**
         * Validates if a stone can be placed at a specific position.
         */
        public static boolean canPlaceStone(GameBoard board, Position position) {
            if (!board.isValidPosition(position)) return false;

            GameBoard.Tile tile = board.getTile(position);
            return tile.isPlayable() && !tile.isOccupied();
        }
    }


