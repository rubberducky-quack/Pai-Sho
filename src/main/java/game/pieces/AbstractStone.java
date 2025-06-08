package game.pieces;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import game.board.Position;
import game.player.PlayerCenk;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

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

    @Serial
    private static final long serialVersionUID = 1L;

    private final String stoneName;
    private final String color;

    @JsonBackReference
    private PlayerCenk owner;

    private Position position; // null means off-board

    public boolean isPlacedOnBoard() {

        return false;
    }

    public PlayerCenk getOwner() {

        return null;
    }

    public void setOwner(PlayerCenk player) {

        return;
    }

    public String getName() {
        return null;
    }

    public void setPosition(Position position) {

        return;
    }

    public String getPosition() {
        return null;
    }

    /**
     * Validates and standardizes the color string.
     *
     * @param color The color string to validate.
     * @return A trimmed, non-empty color string.
     * @throws NullPointerException if the color is null.
     * @throws IllegalArgumentException if the trimmed color is empty.
     */
    protected String validateColor(String color) {
        Objects.requireNonNull(color, "Stone color cannot be null.");
        String trimmedColor = color.trim();
        if (trimmedColor.isEmpty()) {
            throw new IllegalArgumentException("Stone color cannot be empty.");
        }
        return trimmedColor;
    }

    /**
     * Konstruktor der abstrakten Stein-Klasse.
     */
    public AbstractStone(PlayerCenk owner, String stoneName, String color) {
        this.owner = owner;
        this.stoneName = stoneName != null ? stoneName.trim() : "Unnamed";
        this.color = validateColor(color);
        this.position = null;
    }

    /**
     * Checks if moving this stone (assuming it's already on the board at `getPosition()`)
     * to `newPosition` follows the movement rules specific to this type of stone.
     */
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

    public void setOwner(PlayerCenk owner) {
        this.owner = owner;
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
        if (!(o instanceof AbstractStone that)) return false;
        return Objects.equals(stoneName, that.stoneName) &&
                Objects.equals(color, that.color) &&
                Objects.equals(owner, that.owner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stoneName, color, owner);
    }
}
