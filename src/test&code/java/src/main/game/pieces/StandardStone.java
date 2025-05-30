// src/src.main.game/pieces/StandardStone.java
package src.main.game.pieces;

import src.main.game.board.Position;
import src.main.game.player.PlayerCenk;
import java.util.Objects; // For null check in isValidMove

/**
 * Represents a standard src.main.game stone with basic movement capabilities.
 * Moves one step orthogonally.
 */
public class StandardStone extends AbstractStone {

    /**
     * Constructs a StandardStone.
     *
     * @param owner     The player owner.
     * @param stoneName A unique name for this stone (e.g., "Std-1").
     * @param color     The stone's color.
     */
    public StandardStone(PlayerCenk owner, String stoneName, String color) {
        super(owner, stoneName, color);
    }

    /**
     * Validates if a move to `newPosition` is legal for a StandardStone.
     * Rule: Must move exactly one step orthogonally (up, down, left, or right).
     * Assumes the stone is currently placed on the board.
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
            // System.err.println("isValidMove (StandardStone): Stone '" + getName() + "' is not on the board.");
            return false;
        }

        // 2. Cannot move to the same position
        // getPosition() is guaranteed non-null if isPlacedOnBoard() is true
        if (getPosition().equals(newPosition)) {
            // System.err.println("isValidMove (StandardStone): Cannot move to the same position (" + newPosition + ").");
            return false;
        }

        // 3. Use the helper method from AbstractStone for the core movement rule
        return isOneStepOrthogonalMove(newPosition);
    }

    /**
     * Provides a specific string representation for StandardStone (optional).
     * Can rely on AbstractStone's toString if sufficient.
     */
    @Override
    public String toString() {
        // Example: Customize slightly or just call super
        // return "Standard" + super.toString();
        return super.toString(); // Use the representation from AbstractStone
    }

    // Inherits equals() and hashCode() from AbstractStone. No need to override
    // unless StandardStone introduces fields relevant to equality.
}


