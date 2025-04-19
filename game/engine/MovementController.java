// File: game/logic/MovementController.java
package game.engine; // Changed package

import game.board.GameBoard;
import game.board.Position;   // Use Position
import game.pieces.*;     // Use Piece interface
import game.player.Player; // Assuming player_package.Player exists

/**
 * Handles the logic for executing piece movements on the game board.
 * Performs basic validation and updates board and piece states.
 * Does NOT currently validate game-specific movement rules (e.g., allowed move patterns).
 */
public class MovementController {

    /**
     * Attempts to move a piece from a start position to an end position for the current player.
     * Validates basic conditions: start tile has player's piece, end tile is playable and empty.
     * Updates the board and the piece's internal position upon successful move.
     *
     * @param board         The current game board state.
     * @param startPosition The starting position of the piece to move.
     * @param endPosition   The target position to move the piece to.
     * @param currentPlayer The player attempting the move.
     * @return true if the move was successfully executed, false otherwise.
     */
    public boolean movePiece(GameBoard board, Position startPosition, Position endPosition, Player currentPlayer) {

        // --- Input Validation ---
        if (board == null || startPosition == null || endPosition == null || currentPlayer == null) {
            System.err.println("Movement Error: Null parameter provided.");
            return false;
        }
        if (!board.isValidPosition(startPosition) || !board.isValidPosition(endPosition)) {
            System.out.println("Movement Error: Start or end position is outside the board.");
            return false;
        }
        if (startPosition.equals(endPosition)) {
            System.out.println("Movement Info: Start and end positions are the same. No move needed.");
            return false; // Or true, depending on whether attempting a no-op move is considered success
        }


        // --- Get Tiles and Piece ---
        GameBoard.Tile startTile = board.getTile(startPosition);
        GameBoard.Tile endTile = board.getTile(endPosition);
        StandardStone pieceToMove = startTile.getStone(); // Use Piece interface

        // --- Basic Move Rule Checks ---
        // 1. Is there a piece at the start?
        if (pieceToMove == null) {
            System.out.println("Movement Failed: Start position " + startPosition + " is empty.");
            return false;
        }

        // 2. Does the current player own the piece?
        if (pieceToMove.getOwner() != currentPlayer) { // Compare Player objects
            System.out.println("Movement Failed: Player " + currentPlayer.getName() + " does not own the piece at " + startPosition + " (Owner: " + pieceToMove.getOwner().getName() + ")");
            return false;
        }

        // 3. Is the destination tile valid (playable and unoccupied)?
        if (!endTile.isPlayable()) {
            System.out.println("Movement Failed: End position " + endPosition + " is not playable.");
            return false;
        }
        if (endTile.isOccupied()) {
            System.out.println("Movement Failed: End position " + endPosition + " is already occupied by piece " + endTile.getStone().getOwner().getName() + ".");
            return false;
        }

        // --- Execute the Move ---
        // NOTE: Advanced rule validation (e.g., is this move *pattern* legal
        // for this piece?) should happen *before* this point.

        // Update the board state
        startTile.setStone(null);
        endTile.setStone(pieceToMove);

        // Update the piece's internal state (CRITICAL)
        pieceToMove.moveStone(endPosition); // Tell the piece its new position

        System.out.println("Success: Piece '" + pieceToMove.getName() + "' moved from " + startPosition + " to " + endPosition + " by Player " + currentPlayer.getName());
        return true;
    }

    // Potential future method for more complex moves (like jumps)
    // public boolean jumpPiece(...) { ... }
}