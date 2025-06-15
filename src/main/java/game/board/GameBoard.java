package game.board;

import game.pieces.AbstractStone;
import game.player.PlayerCenk;

import java.io.Serial;
import java.util.Objects;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GameBoard implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    public static final int BOARD_WIDTH = 17;
    public static final int BOARD_HEIGHT = 17;

    // Offset for converting between logical (center 0, 0) and array 0-based coordinates
    // For a 17x17 board, center is index 8 (0-16). Offset = 8.
    public static final int CENTER_OFFSET = BOARD_WIDTH / 2;

    // --- Tile Class ---
    public static class Tile implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;

        /** Internal x-coordinate (array index) of this tile */
        private final int x; // represents ARRAY INDEX
        /** Internal y-coordinate (array index) of this tile */
        private final int y; // represents ARRAY INDEX
        private boolean playable;
        private AbstractStone stone;

        // Constructor takes ARRAY indices
        public Tile(int x, int y, boolean playable) {
            this.x = x;
            this.y = y;
            this.playable = playable;
            this.stone = null;
        }

        // Getters for ARRAY indices
        // Gets stored array index
        public int getX() {
            return x;
        }

        // Gets stored array index
        public int getY() {
            return y;
        }

        // Getters for LOGICAL coordinates (calculated from stored array indices x, y)
        /** Calculates and returns the logical x-coordinate (center 0, 0) */
        public int getLogicalX() {
            return x - CENTER_OFFSET;
        }

        public int getLogicalY() {
            return y - CENTER_OFFSET;
        }


        public boolean isPlayable() {
            return playable;
        }

        public void setPlayable(boolean playable) {
            this.playable = playable;
        }

        // Gets stone on this specific tile.
        public AbstractStone getStone() {
            return stone;
        }

        // Sets stone on this speific tile.
        public void setStone(AbstractStone stone) {
            this.stone = stone;
        }

        // Checks if this specific tile is currently occupied by a different stone.
        public boolean isOccupied() {
            return stone != null;
        }

        /**
         * Returns the display symbol according to these rules:
         * - non-playable tiles: "#"
         * - playable tiles with no stone: "."
         * - playable tiles with a stone from player 1: "1"
         * - playable tiles with a stone from player 2: "2"
         */
        @Override
        public String toString() {
            if (!playable) {
                return "#";
            }
            if (stone == null) {
                return ".";
            }
            PlayerCenk owner = stone.getOwner();
            return (owner != null) ? String.valueOf(owner.getID()) : "?";
        }
    }

    // Internal board uses 0-based array indices
    private final Tile[][] board;

    // Initializes all Tiles as playable first, will be turned unplayable later for circular board
    public GameBoard() {
        board = new Tile[BOARD_WIDTH][BOARD_HEIGHT];
        for (int x = 0; x < BOARD_WIDTH; x++) {
            for (int y = 0; y < BOARD_HEIGHT; y++) {
                board[x][y] = new Tile(x, y, true);
            }
        }
    }

    // --- Getters for board dimensions ---
    public int getWidth() { return BOARD_WIDTH; }
    public int getHeight() { return BOARD_HEIGHT; }

    // --- Validation based on Array Indices ---

    /**
     * Checks if the given Array indices are within the board boundaries
     * @param x Internal array x-index (0 to WIDTH - 1)
     * @param y Internal array y-index (0 to HEIGHT - 1)
     * @return true if the array indices are valid, false otherwise
     */
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT;
    }


    // --- Validation based on Position object (which holds ARRAY indices) ---

    /**
     * Checks if the Position object (containing array indices) corresponds to a valid location
     * @param position The Position object (must not be null)
     * @return true if the position's stored indices are valid, false otherwise
     */
    public boolean isValidPosition(Position position) {
        // Overloaded method, takes Position
        // Position's getX() and getY() return stored array indices
        return position != null && isValidPosition(position.x, position.y);
    }


    // --- Validation based on LOGICAL Coordinates ---

    /**
     * Checks if the given LOGICAL coordinates (center 0, 0) map to a valid tile on the board
     * @param logicalX The user-facing x-coordinate (e.g., -8 to 8)
     * @param logicalY The user-facing y-coordinate (e.g., -8 to 8)
     * @return true if the logical coordinates are valid, false otherwise
     */
    public boolean isValidLogicalPosition(int logicalX, int logicalY) {
        // Convert logical to potential array indices
        int x = logicalX + CENTER_OFFSET;
        int y = logicalY + CENTER_OFFSET;
        // Check if these calculated array indices are valid
        return isValidPosition(x, y);
    }

    /**
     * Gets the Tile at specified array indices. Primarily for internal use or when directly working with indices
     * @param x internal array x-index
     * @param y internal array y-index
     * @return Tile object
     * @throws IndexOutOfBoundsException if array indices are out of bounds
     */
    public Tile getTile(int x, int y) {
        if (!isValidPosition(x, y)) {
            throw new IndexOutOfBoundsException("Invalid coordinates: (" + x + ", " + y + "). Board size is " + BOARD_WIDTH + "x" + BOARD_HEIGHT);
        }
        return board[x][y];
    }

    // --- Get Tile using Position object (holds array indices) ---
    // TODO: check if the getTile method above can be deleted

    /**
     * Gets the Tile at location specified by the Position object
     * @param position the Position object containing the required array indices
     * @return Tile object
     * @throws NullPointerException if position is null
     * @throws IndexOutOfBoundsException if position contains invalid indices
     */

    public Tile getTile(Position position) {
        Objects.requireNonNull(position, "Position cannot be null");
        return getTile(position.x, position.y);
    }

    // --- Get Tile using LOGICAL coordinates ---

    /**
     * Gets the Tile at the specified LOGICAL coordinates (center 0, 0)
     * Useful for user input or specific location references
     * @param logicalX The user-facing x-coordinate
     * @param logicalY The user-facing y-coordinate
     * @return The Tile object, or null if logical coordinates are invalid
     */
    public Tile getLogicalTile(int logicalX, int logicalY) {
        if (!isValidLogicalPosition(logicalX, logicalY)) {
            return null;
        }
        // Convert valid logical coords to array indices
        int x = logicalX + CENTER_OFFSET;
        int y = logicalY + CENTER_OFFSET;
        return getTile(x, y);
    }

    public boolean isOccupied(Position position) {
        if (!isValidPosition(position)) {
            return false;
        }
        return getTile(position).isOccupied();
    }

    public boolean setTilePlayableLogical(int logicalX, int logicalY, boolean isPlayable) {
        Tile tile = getLogicalTile(logicalX, logicalY);
        if (tile != null) {
            tile.setPlayable(isPlayable);
            System.out.println("Board log: Tile at logical position: (" + logicalX + ", " + logicalY + ") playable: " + isPlayable);
            return true;
        } else {
            System.err.println("Could not set playability: Invalid logical position: (" + logicalX + ", " + logicalY + ")");
            return false;
        }
    }

    public boolean placeStone(Position position, AbstractStone stone) {
        Objects.requireNonNull(position, "Position cannot be null for placeStone");
        Objects.requireNonNull(stone, "Stone cannot be null for placeStone");

        if (!isValidPosition(position)) {
            System.out.println("Placement failed: Position " + position + " is outside the board.");
            return false;
        }

        Tile tile = getTile(position);
        if (!tile.isPlayable()) {
            System.out.println("Placement failed: Tile " + position + " is not playable.");
            return false;
        }
        if (tile.isOccupied()) {
            System.out.println("Placement failed: Tile " + position + " is already occupied by " + tile.getStone().getName() + ".");
            return false;
        }

        tile.setStone(stone);
        stone.setPosition(position);
        System.out.println("Board Log: Stone '" + stone.getName() + "' for Player " + stone.getOwner().getID() + " placed at " + position + ".");
        return true;
    }

}
