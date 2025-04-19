package game.pieces;
import game.player.Player;
import game.board.Position;

public abstract class AbstractStone implements StoneInterface {
    private final String stoneName;
    private final String color;
    private Position position;
    private final Player owner;

    /**
     * Constructs new AbstractStone.
     * @param owner The player who owns this stome.
     * @param stoneName Stone's Name/Type
     * @param color Stone color
     */

    public AbstractStone(Player owner, String stoneName, String color) {
        if (owner == null) {
            throw new IllegalArgumentException("Stone owner cannot be null/empty");
        }
        this.owner = owner;
        this.stoneName = stoneName;
        this.color = color;
        this.position = null; //not present on the board
    }


    @Override
    public String getColor() {
        return color;
    }

    @Override
    public String getName() {
        return stoneName;
    }

    @Override
    public Player getOwner() {
        return owner;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public abstract void display();


    @Override
 public void moveStone(Position newPosition) {
 this.position = newPosition;
 }

 public Position getPosition() {
 return position;
 }

 public Player getOwner() {
 return owner;
 }

}
 




