package src.main.game.engine.game_loop.turns;

import src.main.game.board.GameBoard;
import src.main.game.board.Position;
import src.main.game.pieces.AbstractStone;
import src.main.game.player.PlayerCenk;

import java.util.Objects; // For null checks

// NOTE: AI genned comments as my head spins lol

/**
 * Handles the logic for validating and executing the movement of a src.main.game piece (AbstractStone)
 * from a starting position to an ending position on the GameBoard.
 * This class centralizes the core rules for a basic move action.
 */
public class MovementController {

    /**
     * Attempts to move a stone owned by the current player from a start position to an end position.
     *
     * This method performs several validation checks:
     * 1. Checks for null inputs.
     * 2. Validates that start and end positions are within board boundaries.
     * 3. Ensures the start and end positions are different.
     * 4. Verifies that a stone exists at the start position.
     * 5. Confirms the stone at the start position belongs to the currentPlayer.
     * 6. Checks if the destination tile is playable.
     * 7. Checks if the destination tile is unoccupied.
     * 8. (Optional but Recommended) Delegates to the stone's `isValidMove` method to check piece-specific movement rules.
     *
     * If all checks pass, it updates the GameBoard by moving the stone and updates the stone's internal position.
     *
     * @param board         The current state of the src.main.game board. Must not be null.
     * @param startPosition The starting position of the piece to move (must contain valid array indices). Must not be null.
     * @param endPosition   The target position to move the piece to (must contain valid array indices). Must not be null.
     * @param currentPlayer The player attempting the move. Must not be null.
     * @return true if the move was successfully validated and executed, false otherwise (with error messages printed to System.err).
     */
    public boolean movePiece(GameBoard board, Position startPosition, Position endPosition, PlayerCenk currentPlayer) {

        // --- 1. Input Validation ---
        try {
            Objects.requireNonNull(board, "GameBoard cannot be null.");
            Objects.requireNonNull(startPosition, "Start Position cannot be null.");
            Objects.requireNonNull(endPosition, "End Position cannot be null.");
            Objects.requireNonNull(currentPlayer, "Current Player cannot be null.");
        } catch (NullPointerException e) {
            System.err.println("Movement Error: " + e.getMessage());
            return false;
        }

        // --- 2. Board Boundary and Position Validation ---
        if (!board.isValidPosition(startPosition)) {
            System.err.println("Movement Error: Start position " + startPosition + " ["+ startPosition.toArrayString() +"] is outside the board.");
            return false;
        }
        if (!board.isValidPosition(endPosition)) {
            System.err.println("Movement Error: End position " + endPosition + " ["+ endPosition.toArrayString() +"] is outside the board.");
            return false;
        }

        // --- 3. Ensure Different Start/End ---
        if (startPosition.equals(endPosition)) {
            System.err.println("Movement Error: Start and end positions cannot be the same (" + startPosition + ").");
            // Displaying an info message might be better if this isn't strictly an error
            // System.out.println("Movement Info: Start and end positions are the same. No move performed.");
            return false; // Moving to the same spot is not a valid src.main.game turn action
        }

        // --- Get Tiles and Stone (safe now due to boundary checks) ---
        GameBoard.Tile startTile = board.getTile(startPosition);
        GameBoard.Tile endTile = board.getTile(endPosition);
        AbstractStone stoneToMove = startTile.getStone();

        // --- 4. Check if Stone Exists at Start ---
        if (stoneToMove == null) {
            System.err.println("Movement Error: No stone found at start position " + startPosition + ".");
            return false;
        }

        // --- 5. Check Ownership ---
        if (!stoneToMove.getOwner().equals(currentPlayer)) {
            System.err.println("Movement Error: Player " + currentPlayer.getPlayername() + " (ID: " + currentPlayer.getID() + ") does not own the stone '" + stoneToMove.getName() + "' at " + startPosition + " (Owned by " + stoneToMove.getOwner().getPlayername() + " ID: " + stoneToMove.getOwner().getID() +").");
            return false;
        }

        // --- 6. Check Destination Playable ---
        if (!endTile.isPlayable()) {
            System.err.println("Movement Error: Destination tile " + endPosition + " is not playable.");
            return false;
        }

        // --- 7. Check Destination Occupancy ---
        if (endTile.isOccupied()) {
            System.err.println("Movement Error: Destination tile " + endPosition + " is already occupied by '" + endTile.getStone().getName() + "' (Owner: " + endTile.getStone().getOwner().getPlayername() + ").");
            return false;
        }

        // --- 8. Check Stone-Specific Movement Rules ---
        // This delegates validation of the *type* of move (e.g., orthogonal, distance) to the stone itself.
        if (!stoneToMove.isValidMove(endPosition)) {
            System.err.println("Movement Error: The move from " + startPosition + " to " + endPosition + " is not valid for the stone type '" + stoneToMove.getName() + "'.");
            // The stone's isValidMove method might print more specific reasons.
            return false;
        }

        // --- All Validations Passed: Execute the Move ---
        startTile.setStone(null);       // Remove stone reference from the starting tile
        endTile.setStone(stoneToMove); // Add stone reference to the ending tile

        // CRUCIAL: Update the stone's internal knowledge of its position
        stoneToMove.setPosition(endPosition);

        // --- Success Feedback ---
        System.out.println("Movement Success: Moved '" + stoneToMove.getName() + "' from " + startPosition + " to " + endPosition + " for " + currentPlayer.getPlayername() + ".");
        return true;
    }

}