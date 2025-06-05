package game.pieces;

import game.board.Position;
import game.player.PlayerCenk;

/**
 * Represents an immovable "Rock" stone that cannot be captured or moved once placed.
 * Can be placed on any free tile during setup, but becomes permanent afterward.
 */
public class RockStone extends AbstractStone {

    /**
     * Constructs a RockStone.
     *
     * @param owner     The player who owns this rock (though ownership has no gameplay effect).
     * @param stoneName A unique name (e.g., "Rock-1").
     * @param color     The stone's color (typically neutral like "Gray").
     */
    public RockStone(PlayerCenk owner, String stoneName, String color) {
        super(owner, stoneName, color);
    }

    /**
     * Overrides isValidMove: Rock stones can NEVER move after placement.
     * This method always returns false, regardless of the input.
     *
     * @param newPosition Ignored (unused).
     * @return false (always immovable).
     */
    @Override
    public boolean isValidMove(Position newPosition) {
        return false; // Rocks are immovable!
    }

    /**
     * Overrides setPosition to prevent accidental repositioning.
     * Only allows setting a position ONCE (when initially placed).
     *
     * @param position The new position (or null to remove from board).
     * @throws IllegalStateException if attempting to change position after placement.
     */
    @Override
    public void setPosition(Position position) {
        if (isPlacedOnBoard() && position != null) {
            throw new IllegalStateException("RockStone cannot be moved after placement!");
        }
        super.setPosition(position);
    }

    /**
     * Custom string representation for debugging.
     */
    @Override
    public String toString() {
        return String.format("RockStone[%s, Pos:%s]",
                getColor(),
                (getPosition() != null ? getPosition().toString() : "Unplaced")
        );
    }
}
