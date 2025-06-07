package game.board;

import game.pieces.AbstractStone;
import game.player.PlayerCenk;

import java.util.Objects;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GameBoard implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final int BOARD_WIDTH = 17;
    public static final int BOARD_HEIGHT = 17;

    // Offset for converting between logical (center 0, 0) and array 0-based coordinates
    // For a 17x17 board, center is index 8 (0-16). Offset = 8.
    public static final int CENTER_OFFSET = BOARD_WIDTH / 2;

    // --- Tile Class ---
    public static class Tile implements Serializable {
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
        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        // Getters for LOGICAL coordinates (calculated from stored array indices x, y)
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

        public AbstractStone getStone() {
            return stone;
        }

        public void setStone(AbstractStone stone) {
            this.stone = stone;
        }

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
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT;
    }

    // --- Validation based on Position object (which holds ARRAY indices) ---
    public boolean isValidPosition(Position position) {
        return position != null && isValidPosition(position.x, position.y);
    }

    // --- Validation based on LOGICAL Coordinates ---
    public boolean isValidLogicalPosition(int logicalX, int logicalY) {
        int x = logicalX + CENTER_OFFSET;
        int y = logicalY + CENTER_OFFSET;
        return isValidPosition(x, y);
    }

    public Tile getTile(int x, int y) {
        if (!isValidPosition(x, y)) {
            throw new IndexOutOfBoundsException("Invalid coordinates: (" + x + ", " + y + "). Board size is " + BOARD_WIDTH + "x" + BOARD_HEIGHT);
        }
        return board[x][y];
    }

    public Tile getTile(Position position) {
        Objects.requireNonNull(position, "Position cannot be null");
        return getTile(position.x, position.y);
    }

    public Tile getLogicalTile(int logicalX, int logicalY) {
        if (!isValidLogicalPosition(logicalX, logicalY)) {
            return null;
        }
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
