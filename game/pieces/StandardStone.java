package game.pieces;
import game.board.Position;
import game.player.Player;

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
    public StandardStone(Player owner, String stoneName, String color) {
        super(owner, stoneName, color);
    }

    /**
     * Displays information about current/ standard stone to console.
     */
    @Override
    public void display() {
        System.out.println("Standard Stone: "+ getName() + ", Color: " + getColor() + ", Owner: " + getOwner().getName() + ", Pos: " + getPosition());
    }

    /**
     * Updates Position of stone's and log's move to specific stone type.
     * @param newPosition new Position for the Stone
     */
    @Override
    public void moveStone(Position newPosition) {
        Position oldPosition = getPosition(); //call parent's move to update internal position
        super.moveStone(newPosition);
        //Log move with specific details
        System.out.println("Action Log: Standard Stone '" + getName() + "' moved from " + oldPosition + " to " + newPosition + "by Player #" + getOwner().getId());
    }
}



