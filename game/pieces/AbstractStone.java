package game.pieces;
import game.board.Position;
import game.player.PlayerCenk;

public abstract class AbstractStone {
    private final String stoneName;
    private final String color;
    private Position position;
    private final PlayerCenk owner;

    /**
     * Constructs new AbstractStone.
     * @param owner The player who owns this stome.
     * @param stoneName Stone's Name/Type
     * @param color Stone color
     */

    public AbstractStone(PlayerCenk owner, String stoneName, String color) {
        if (owner == null) {
            throw new IllegalArgumentException("Stone owner cannot be null/empty");
        }
        this.owner = owner;
        this.stoneName = stoneName;
        this.color = validateColor(color);
        this.position = null; //not present on the board
    }
    private String validateColor(String color) {
        if (color == null || color.isEmpty()) {
            throw new IllegalArgumentException("Stone color cannot be null/empty");
        }
        return color;
    }

    public abstract boolean isValidMove(Position newPosition);

    protected boolean isOrthogonalMove(Position newPosition) {
        if (position == null) return false;
        int dx = Math.abs(position.getX() - newPosition.getX());
        int dy = Math.abs(position.getY() - newPosition.getY());
        return (dx == 1 && dy == 0) || (dx == 0 && dy == 1);
    }



    public void setPosition(Position position) {
 this.position = position;
    }


    public String getColor() {
        return color;
    }

    public String getName() {
        return stoneName;
    }

    public PlayerCenk getOwner() {
        return owner;
    }

    public Position getPosition() {
        return position;
    }

    public boolean isPlacedOnBoard() {
        return position != null;
    }

    public boolean belongsTo(PlayerCenk player) {
        return owner.equals(player);
    }

}







 




