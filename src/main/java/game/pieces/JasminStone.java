package game.pieces;

import game.board.Position;
import game.player.PlayerCenk;
import java.util.Objects;

/**
 * Represents a Jasmine stone that can move up to 3 steps in a single direction.
 * Movement can be orthogonal (horizontal/vertical) but not diagonal.
 */
public class JasminStone extends AbstractStone {

    /**
     * Constructs a JasminStone.
     *
     * @param owner     The player owner.
     * @param stoneName A unique name for this stone (e.g., "Jasmin-1").
     * @param color     The stone's color.
     */
    public JasminStone(PlayerCenk owner, String stoneName, String color) {
        super(owner, stoneName, color);
    }

    /**
     * Validates if a move to `newPosition` is legal for a JasminStone.
     * Rule: Can move 1-3 steps in one orthogonal direction (same row or column).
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

        // 3. Check if movement is in one direction (orthogonal)
        int dx = Math.abs(currentPos.getX() - newPosition.getX());
        int dy = Math.abs(currentPos.getY() - newPosition.getY());

        // Must be moving in straight line (either horizontal or vertical)
        if (!(dx == 0 || dy == 0)) {
            return false;
        }

        // 4. Check distance (1-3 steps)
        int distance = dx + dy; // Since one of them is 0, this gives the actual distance
        return distance >= 1 && distance <= 3;
    }

    // Optional: Custom toString()
    @Override
    public String toString() {
        return "Jasmin" + super.toString();
    }
}