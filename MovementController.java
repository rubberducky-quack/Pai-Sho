import game.pieces.StandardStone;
import player_package.*;
import game_board_movement.*;
//for later refactor stone usages done by gianni (me) so they use cenks classes correctly
public class MovementController {
    /**
     * Moves a stone from start coordinate to end coordinate based on the provided move vector.
     * - The starting tile is occupied by the current player's stone.
     * - The destination tile is both playable and unoccupied.
     * 
     * @param board       The current game board.
     * @param moveVector contains the start and end coordinates of the move.
     * @param currentPlayer     identifier of current player
     * @return true if the move was executed successfully; false otherwise.
     */
    public boolean moveStone(GameBoard board, MoveVector moveVector, Player currentPlayer) {
        // Get the start and end coordinates from the move vector
        Coordinate start = moveVector.getStart();
        Coordinate end = moveVector.getEnd();
        
        GameBoard.Tile startTile = board.getTile(start.getX(), start.getY());
        GameBoard.Tile endTile = board.getTile(end.getX(), end.getY());

        // Check if the start tile is occupied
        if (!startTile.isOccupied()) {
            System.out.println("Start tile is not occupied by the current player's stone.");
            return false;
        }
        // Check if Stone is owned by current player
        StandardStone stone = startTile.getStone();
        if (stone.getOwner() != currentPlayer.getId()) {
            System.out.println("The current player does not own the stone at the start position.");
            return false;
        }
        // Check if the end tile is both playable and unoccupied
        if (!endTile.isPlayable() || endTile.isOccupied()) {
            System.out.println("End tile is not playable or already occupied.");
            return false;
        }
        // // Move the stone from the start tile to the end tile
        // startTile.setStone(null);
        // endTile.setStone(stone);
        // System.out.println("Stone moved from (" + start.getX() + ", " + start.getY() + ") to (" + end.getX() + ", " + end.getY() + ").");
        // return true;
        int dx = moveVector.getDeltaX();
        int dy = moveVector.getDeltaY();

        // Move the stone from the start tile to the end tile

        startTile.setStone(null);
        endTile.setStone(stone);
        System.out.println("Stone moved from (" + start.getX() + ", " + start.getY() + ") to (" + end.getX() + ", " + end.getY() + ").");
        return true;
    }
}
