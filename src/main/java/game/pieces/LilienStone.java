package game.pieces;

import game.board.Position;
import game.player.PlayerCenk;
import java.util.Objects;

/**
 * Represents a Lily stone that moves in an "L"-shape:
 * 2 fields in one direction (horizontal/vertical) and then 1 field perpendicular.
 * Total movement range: up to 3 fields (2+1).
 */
public class LilienStone extends AbstractStone {

    /**
     * Constructs a LilienStone.
     *
     * @param owner     The player owner.
     * @param stoneName A unique name for this stone (e.g., "Lily-1").
     * @param color     The stone's color.
     */
    public LilienStone(PlayerCenk owner, String stoneName, String color) {
        super(owner, stoneName, color);
    }

    /**
     * Validates if a move to `newPosition` is legal for a LilienStone.
     * Rule: Must move in an "L"-shape (2 fields in one direction + 1 field perpendicular).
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
        Position currentPos = getPosition();
        if (currentPos.equals(newPosition)) {
            return false;
        }

        // 3. Calculate coordinate differences
        int dx = Math.abs(currentPos.getX() - newPosition.getX());
        int dy = Math.abs(currentPos.getY() - newPosition.getY());

        // 4. Check for "L"-shape movement (2-1 or 1-2 pattern)
        return (dx == 2 && dy == 1) || (dx == 1 && dy == 2);
    }

    // Optional: Custom toString() for easy identification
    @Override
    public String toString() {
        return "Lily" + super.toString();
    }
}