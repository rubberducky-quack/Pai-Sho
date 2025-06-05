package game.pieces;

import game.board.Position;
import game.player.PlayerCenk;
import java.util.Objects; // For null checks and hashing

/**
 * Represents the fundamental concept of a src.main.game piece (stone).
 * Stores common properties like owner, name, color, and position.
 * Defines the contract for piece-specific movement validation.
 */
@SuppressWarnings("JvmLinesOfCodeInspection")
public abstract class AbstractStone {

    private final String stoneName;
    private final String color;
    private final PlayerCenk owner;
    private Position position; // Current position on the board (null if off-board)

    /**
     * Constructs a new AbstractStone.
     *
     * @param owner     The player who owns this stone. Must not be null.
     * @param stoneName The name/type of the stone (e.g., "Standard", "Flower"). Must not be null/empty.
     * @param color     The color of the stone. Must not be null/empty.
     */
    public AbstractStone(PlayerCenk owner, String stoneName, String color) {
        this.owner = Objects.requireNonNull(owner, "Stone owner cannot be null.");
        this.stoneName = Objects.requireNonNull(stoneName, "Stone name cannot be null.").trim();
        this.color = validateColor(color); // Use validation method

        if (this.stoneName.isEmpty()) {
            throw new IllegalArgumentException("Stone name cannot be empty.");
        }

        this.position = null; // Stone starts off the board
    }

    /** Validates and standardizes the color string. */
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
        Objects.requireNonNull(newPosition, "New position cannot be null for orthogonal check.");
        if (!isPlacedOnBoard()) {
            return false; // Cannot make a move if not on the board
        }
        // Calculate difference in array indices
        int dx = Math.abs(this.position.getX() - newPosition.getX());
        int dy = Math.abs(this.position.getY() - newPosition.getY());

        // Exactly one step total distance (Manhattan distance) means one step orthogonal
        return (dx + dy == 1);
    }

    // --- Getters ---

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
     * @return The Position object (containing array indices) or null if off-board.
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Checks if the stone is currently considered to be on the src.main.game board.
     * @return true if the stone has a non-null position, false otherwise.
     */
    public boolean isPlacedOnBoard() {
        return this.position != null;
    }

    /**
     * Checks if this stone belongs to the specified player.
     * @param player The player to check ownership against.
     * @return true if the players are equal (based on PlayerCenk.equals), false otherwise.
     */
    public boolean belongsTo(PlayerCenk player) {
        return player != null && this.owner.equals(player);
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
                owner.getPlayername(), // Keep it concise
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
        if (o == null || getClass() != o.getClass()) return false;
        AbstractStone that = (AbstractStone) o;
        // Based on intrinsic properties, not current position
        return owner.equals(that.owner) &&
                stoneName.equals(that.stoneName) &&
                color.equals(that.color);
    }

    /**
     * Calculates hash code based on owner, name, and color.
     */
    @Override
    public int hashCode() {
        return Objects.hash(owner, stoneName, color);
    }
}

 




