package game.pieces;

import game.board.Position;
import game.player.PlayerCenk;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a standard game stone with basic movement capabilities.
 * Moves one step orthogonally (up, down, left, or right).
 */
public class StandardStone extends AbstractStone {

    /**
     * Default constructor for Jackson (used internally when fields are set later).
     * Avoid using directly in code – only needed for deserialization fallback.
     */
    public StandardStone() {
        super(null, "unnamed", "unknown");
    }

    /**
     * Jackson constructor with annotations for deserialization.
     * Note: 'owner' might be set later via @JsonBackReference, so null is temporarily tolerated.
     *
     * @param owner     The player who owns this stone (can be null during deserialization).
     * @param stoneName The unique name of the stone.
     * @param color     The color of the stone.
     */
    @JsonCreator
    public StandardStone(
            @JsonProperty("owner") PlayerCenk owner,
            @JsonProperty("stoneName") String stoneName,
            @JsonProperty("color") String color) {
        super(owner, stoneName, color);
    }


    /**
     * Validates if a move to the new position is legal.
     * A StandardStone can only move one step orthogonally.
     *
     * @param newPosition The target position. Must not be null.
     * @return true if move pattern is valid, false otherwise.
     */
    @Override
    public boolean isValidMove(Position newPosition) {
        Objects.requireNonNull(newPosition, "New position cannot be null.");

        if (!isPlacedOnBoard()) return false;
        if (getPosition().equals(newPosition)) return false;

        return isOneStepOrthogonalMove(newPosition);
    }

    private boolean isOneStepOrthogonalMove(Position newPosition) {
        return false;
    }

    private Object getPosition() {
        return null;
    }

    private boolean isPlacedOnBoard() {
        return false;
    }

    /**
     * Custom string representation.
     * Delegates to abstractStone.
     */
    @Override
    public String toString() {
        return super.toString();
    }

    // equals() and hashCode() are inherited from abstractStone.
}

