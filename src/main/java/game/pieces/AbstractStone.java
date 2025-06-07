package game.pieces;

import com.fasterxml.jackson.annotation.JsonProperty;
import game.board.Position;
import game.player.PlayerCenk;
import java.io.Serializable;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type" // Required for polymorphic deserialization
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = StandardStone.class, name = "standard")
})
@JsonIgnoreProperties(ignoreUnknown = true)
public abstract class AbstractStone implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String stoneName;
    private final String color;

    @JsonBackReference // Jackson will inject the PlayerCenk that owns this stone
    private PlayerCenk owner;

    private Position position; // null means off-board

    public AbstractStone(PlayerCenk owner, String stoneName, String color) {
        this.owner = owner; // allow null during deserialization
        this.stoneName = stoneName != null ? stoneName.trim() : "Unnamed";
        this.color = color != null ? color.trim() : "Unknown";
        this.position = null;
    }

    public abstract boolean isValidMove(Position newPosition);

    protected boolean isOneStepOrthogonalMove(Position newPosition) {
        Objects.requireNonNull(newPosition, "New position cannot be null.");
        if (!isPlacedOnBoard()) return false;

        int dx = Math.abs(position.getX() - newPosition.getX());
        int dy = Math.abs(position.getY() - newPosition.getY());
        return dx + dy == 1;
    }
    @JsonProperty("name")

    public String getName() {
        return stoneName;
    }

    public String getColor() {
        return color;
    }

    public PlayerCenk getOwner() {
        return owner;
    }

    public Position getPosition() {
        return position;
    }

    public boolean isPlacedOnBoard() {
        return this.position != null;
    }

    public boolean belongsTo(PlayerCenk player) {
        return player != null && player.equals(this.owner);
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return String.format("%s[%s, %s, Pos:%s]",
                stoneName,
                (owner != null ? owner.getPlayername() : "NoOwner"),
                color,
                (position != null ? position.toString() : "Off-board"));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AbstractStone)) return false;
        AbstractStone that = (AbstractStone) o;
        return Objects.equals(stoneName, that.stoneName) &&
                Objects.equals(color, that.color) &&
                Objects.equals(owner, that.owner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stoneName, color, owner);
    }
    public void setOwner(PlayerCenk owner) {
        this.owner = owner;
    }
}
