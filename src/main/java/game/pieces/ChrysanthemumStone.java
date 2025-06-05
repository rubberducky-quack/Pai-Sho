package game.pieces;

import game.board.Position;
import game.player.PlayerCenk;
import java.util.Objects;

/**
 * Represents a Chrysanthemum stone that moves in an extended "L"-shape:
 * 2 fields in one direction (horizontal/vertical) and then 2 fields perpendicular.
 * Total movement range: 4 fields (2+2).
 */
public class ChrysanthemumStone extends AbstractStone {

    /**
     * Constructs a ChrysanthemumStone.
     *
     * @param owner     The player owner.
     * @param stoneName A unique name for this stone (e.g., "Chrys-1").
     * @param color     The stone's color.
     */
    public ChrysanthemumStone(PlayerCenk owner, String stoneName, String color) {
        super(owner, stoneName, color);
    }

    /**
     * Validates if a move to `newPosition` is legal for a ChrysanthemumStone.
     * Rule: Must move in a "double-L"-shape (2 fields in one direction + 2 fields perpendicular).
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

        // 4. Check for "double-L"-shape movement (2-2 pattern)
        return (dx == 2 && dy == 2);
    }

    // Optional: Custom toString() for easy identification
    @Override
    public String toString() {
        return "Chrysanthemum" + super.toString();
    }
}
