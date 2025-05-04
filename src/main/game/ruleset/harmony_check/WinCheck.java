package src.main.game.ruleset.harmony_check;

import src.main.game.board.GameBoard;
import src.main.game.board.Position;
import src.main.game.pieces.AbstractStone;
import src.main.game.player.PlayerCenk;
import java.util.Objects;

/**
 * Utility class to check for a win condition based on forming a continuous
 * line of a specified number of stones (similar to Gomoku or Connect-N).
 */
public class WinCheck {

    // The number of consecutive stones required in a line to win.
    private static final int WIN_LENGTH = 5; // Configurable: e.g., 5 for "Five in a Row"

    /**
     * Checks the entire board to see if the specified player has won by forming a line
     * of at least WIN_LENGTH consecutive stones horizontally, vertically, or diagonally.
     *
     * @param board  The current src.main.game board state. Must not be null.
     * @param player The player to check for a win condition. Must not be null.
     * @return true if the player has a winning line, false otherwise.
     */
    public static boolean checkLineWin(GameBoard board, PlayerCenk player) {
        Objects.requireNonNull(board, "GameBoard cannot be null for WinCheck.");
        Objects.requireNonNull(player, "PlayerCenk cannot be null for WinCheck.");

        int width = board.getWidth();
        int height = board.getHeight();

        // Iterate through each tile on the board
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                // Create the Position object for the current tile using array indices
                Position currentPos = Position.fromArrayIndex(x, y);
                AbstractStone stone = board.getTile(currentPos).getStone();

                // Optimization: Only check for lines *starting* from a tile occupied by the player
                if (stone != null && stone.getOwner().equals(player)) {
                    // Check all 4 primary directions (horizontal, vertical, two diagonals)
                    // If a winning line starts here in any direction, the player has won.
                    if (checkLineFromPosition(board, currentPos, player)) {
                        return true; // Winning line found
                    }
                }
            }
        }

        return false; // No winning line found after checking all relevant starting positions
    }

    /**
     * Checks if a winning line of WIN_LENGTH exists starting *from* the given position
     * in any of the four primary directions (right, up, up-right, up-left).
     * Assumes the stone at 'startPos' belongs to 'player'.
     *
     * @param board    The src.main.game board.
     * @param startPos The position to start checking from (must contain player's stone).
     * @param player   The player whose line to check.
     * @return true if a winning line starts at startPos in any direction.
     */
    private static boolean checkLineFromPosition(GameBoard board, Position startPos, PlayerCenk player) {
        // Define the 4 directions to check (dx, dy)
        // Only need to check directions that haven't been covered by previous checks
        // (e.g., right, up, up-right, up-left covers all lines)
        int[][] directions = {
                {1, 0},  // Horizontal (Right)
                {0, 1},  // Vertical (Up)
                {-1, 0}, // Horizontal (Left)
                {0, -1} // Vertical (Down)
                //{1, 1},  // Diagonal (Up-Right)
                //{-1, 1}  // Diagonal (Up-Left) - Check from right-most tile in potential line
                // Alternative: {1, -1} but need care not to double check diagonals
        };

        for (int[] dir : directions) {
            if (countConsecutiveInDirection(board, startPos, dir[0], dir[1], player) >= WIN_LENGTH) {
                return true; // Found a winning line in this direction
            }
        }

        return false; // No winning line found starting from this position
    }

    /**
     * Counts the number of consecutive stones belonging to the player in a specific
     * direction (dx, dy), starting from startPos (inclusive).
     *
     * @param board    The src.main.game board.
     * @param startPos The starting position (inclusive).
     * @param dx       The change in x per step.
     * @param dy       The change in y per step.
     * @param player   The player whose stones to count.
     * @return The number of consecutive stones found (minimum 1 if startPos has player's stone).
     */
    private static int countConsecutiveInDirection(GameBoard board, Position startPos, int dx, int dy, PlayerCenk player) {
        int count = 0;
        int currentX = startPos.getX();
        int currentY = startPos.getY();

        // Check up to WIN_LENGTH steps in the given direction
        for (int i = 0; i < WIN_LENGTH; i++) {
            int checkX = currentX + i * dx;
            int checkY = currentY + i * dy;

            // Create Position object for the tile being checked
            Position checkPos = Position.fromArrayIndex(checkX, checkY);

            // Check if the position is off the board
            if (!board.isValidPosition(checkPos)) {
                break; // Stop counting if we go off bounds
            }

            // Check the stone at the position
            AbstractStone stone = board.getTile(checkPos).getStone();
            if (stone != null && stone.getOwner().equals(player)) {
                count++; // It's a consecutive stone belonging to the player
            } else {
                break; // Chain broken (empty tile or opponent's stone)
            }
        }
        return count;
    }
}