package game.pieces;

import game.board.Position;
import game.player.PlayerCenk;
import java.util.Objects;

/**
 * Represents a Rose stone that moves diagonally (max 5 steps per move).
 */
public class RoseStone extends AbstractStone {
    private static final int MAX_DIAGONAL_STEPS = 5;

    /**
     * Constructs a RoseStone.
     *
     * @param owner     The player owner.
     * @param stoneName A unique name for this stone (e.g., "Rose-1").
     * @param color     The stone's color.
     */
    public RoseStone(PlayerCenk owner, String stoneName, String color) {
        super(owner, stoneName, color);
    }

    /**
     * Validates if a move to `newPosition` is legal for a RoseStone.
     * Rule: Must move diagonally (same absolute x and y difference) with max 5 steps.
     * Does NOT check board state (occupancy, playability).
     *
     * @param newPosition The potential target position. Must not be null.
     * @return true if the move pattern is valid, false otherwise.
     */
    @Override
    public boolean isValidMove(Position newPosition) {
        Objects.requireNonNull(newPosition, "New position cannot be null for isValidMove check.");

        // 1. Must be on the board to move
        if (!isPlacedOnBoard()) {
            return false;
        }

        // 2. Cannot move to the same position
        if (getPosition().equals(newPosition)) {
            return false;
        }

        // 3. Calculate position differences
        int dx = Math.abs(getPosition().getX() - newPosition.getX());
        int dy = Math.abs(getPosition().getY() - newPosition.getY());

        // 4. Check for diagonal move (dx == dy) within max steps
        return (dx == dy) && (dx > 0) && (dx <= MAX_DIAGONAL_STEPS);
    }

    private Position getPosition() {
        return null;
    }

    /**
     * Provides a specific string representation for RoseStone.
     */
    @Override
    public String toString() {
        return "Rose" + super.toString();
    }
}
