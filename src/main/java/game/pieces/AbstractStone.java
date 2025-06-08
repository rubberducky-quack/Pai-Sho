package game.pieces;

import com.fasterxml.jackson.annotation.JsonProperty;
import game.board.Position;
import game.player.PlayerCenk;

import java.io.Serial;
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
    @Serial
    private static final long serialVersionUID = 1L;

    public AbstractStone(PlayerCenk owner, String stoneName, String color) {

    }

    public abstract boolean isValidMove(Position newPosition);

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
     * Represents the fundamental concept of a src.main.game piece (stone).
     * Stores common properties like owner, name, color, and position.
     * Defines the contract for piece-specific movement validation.
     */
    @SuppressWarnings("JvmLinesOfCodeInspection")
    public abstract class abstractStone {

        private final String stoneName;
        private final String color;

        @JsonBackReference // Jackson will inject the PlayerCenk that owns this stone
        private PlayerCenk owner;

        private Position position; // null means off-board

        public abstractStone(PlayerCenk owner, String stoneName, String color) {
            this.owner = owner; // allow null during deserialization
            this.stoneName = stoneName != null ? stoneName.trim() : "Unnamed";
            this.color = color != null ? color.trim() : "Unknown";
            this.position = null;
        }

        /**
         * Validates and standardizes the color string.
         */
        private String validateColor(String color) {
            Objects.requireNonNull(color, "Stone color cannot be null.");
            String trimmedColor = color.trim();
            if (trimmedColor.isEmpty()) {
                throw new IllegalArgumentException("Stone color cannot be empty.");
            }
            return trimmedColor;
        }

        /**
         * Checks if moving this stone (assuming it's already on the board at `getPosition()`)
         * to `newPosition` follows the movement rules specific to this type of stone.
         * This method SHOULD NOT check board boundaries, tile playability, or occupancy –
         * those are responsibilities of the MovementController or GameBoard.
         *
         * @param newPosition The potential target position. Must not be null.
         * @return true if the move *pattern* is valid for this stone type, false otherwise.
         */
        public abstract boolean isValidMove(Position newPosition);

        /**
         * Helper method to check if a potential move is exactly one step orthogonally
         * (horizontally or vertically) from the stone's current position.
         *
         * @param newPosition The potential target position. Must not be null.
         * @return true if the move is one step orthogonally, false otherwise or if the stone isn't placed.
         */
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

        /**
         * Gets the current position of the stone.
         *
         * @return The Position object (containing array indices) or null if off-board.
         */
        public Position getPosition() {
            return position;
        }

        /**
         * Checks if the stone is currently considered to be on the src.main.game board.
         *
         * @return true if the stone has a non-null position, false otherwise.
         */
        public boolean isPlacedOnBoard() {
            return this.position != null;
        }

        /**
         * Checks if this stone belongs to the specified player.
         *
         * @param player The player to check ownership against.
         * @return true if the players are equal (based on PlayerCenk.equals), false otherwise.
         */
        public boolean belongsTo(PlayerCenk player) {
            return player != null && player.equals(this.owner);
        }


        // --- Setters ---

        /**
         * **Internal Use Only:** Updates the stone's internal position state.
         * This should ONLY be called by trusted classes (like GameBoard or MovementController)
         * after the corresponding action has been successfully performed on the board.
         *
         * @param position The new position of the stone, or null if removed from the board.
         */
        public void setPosition(Position position) {
            this.position = position;
            // Optional: Add logging here if needed for debugging stone state changes
            // System.out.println("DEBUG: Stone '" + stoneName + "' position set to " + (position != null ? position.toArrayString() : "null"));
        }

        // --- Overrides ---

        /**
         * Provides a basic string representation for debugging.
         */
        @Override
        public String toString() {
            return String.format("%s[%s, %s, Pos:%s]",
                    stoneName,
                    (owner != null ? owner.getPlayername() : "NoOwner"),
                    color,
                    (position != null ? position.toString() : "Off-board"));
        }

        /**
         * Defines equality based on owner, name, and color.
         * Position is NOT included, as two identical stones might be at different places or one off-board.
         * If you need to distinguish identical stones (e.g., Std-1 vs Std-2), the name must be unique.
         */
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof abstractStone that)) return false;
            return Objects.equals(stoneName, that.stoneName) &&
                    Objects.equals(color, that.color) &&
                    Objects.equals(owner, that.owner);
        }

        /**
         * Calculates hash code based on owner, name, and color.
         */
        @Override
        public int hashCode() {
            return Objects.hash(stoneName, color, owner);
        }

        public void setOwner(PlayerCenk owner) {
            this.owner = owner;
        }
    }
}

 




