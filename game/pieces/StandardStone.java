package game.pieces;
import game.board.Position;
import game.player.PlayerCenk;

/**
 * Standard/ basic game stone
 * Log/ Logging refers to providing information to record it and/or make debugging mor informative [for teammembers -Gianni]
 */
public class StandardStone extends AbstractStone {

    /**
     * Constructs StandardStone class.
     * @param owner owner of a particular stone.
     * @param stoneName Name of current stone, for now something like "bscStone" -> later if new stonetypes are added "flower" etc.
     * @param color color of particular stone, one stone-color per player -> double unique ID (Player-ID/Stone-Color) redundant?
     */
    public StandardStone(PlayerCenk owner, String stoneName, String color) {
        super(owner, stoneName, color);
    }

    @Override
    public boolean isValidMove(Position newPosition) {
        // Check if stone is placed and not moving to current position
        if (!isPlacedOnBoard() || getPosition().equals(newPosition)) {
            return false;
        }

        // Standard Pai Sho movement: Exactly 1 field orthogonally
        int dx = Math.abs(getPosition().getX() - newPosition.getX());
        int dy = Math.abs(getPosition().getY() - newPosition.getY());

        return (dx == 1 && dy == 0) || (dx == 0 && dy == 1); // Horizontal/vertical only
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s)",
                getName(), getColor(),
                isPlacedOnBoard() ? getPosition() : "unplaced");
    }
}





