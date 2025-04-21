package game.board;

import game.player.Player;
import game.pieces.StoneInterface;
import game.pieces.StandardStone;
import game.board.Position;
import java.util.Objects;

public class GameBoard {

    public static final int BOARD_WIDTH = 17;
    public static final int BOARD_HEIGHT = 17;

    // Offeset for converting between logical (center 0, 0) and array 0-based coordinates
    // For a 17x17 board, center is index 8 (0-16). Offset = 8.
    public static final int CENTER_OFFSET = BOARD_WIDTH / 2;

    // --- Tile Class ---
    public static class Tile {
        /** internal x-coordinate (array index) of this tile */
        private final int x; // represents ARRAY INDEX
        /** The internal y-coordinate (array index) of this tile */
        private final int y; // represents ARRAY INDEx
        private boolean playable;
        private StoneInterface stone;

        public Tile(int x, int y, boolean playable) {
            this.x = x;
            this.y = y;
            this.playable = playable;
            this.stone = null;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean isPlayable() {
            return playable;
        }

        public void setPlayable(boolean playable) {
            this.playable = playable;
        }

        // Gets stone on this specific tile.
        public StoneInterface getStone() {
            return stone;
        }

        // Sets stone on this speific tile.
        public void setStone(StoneInterface stone) {
            this.stone = stone;
        }

        // Checks if this specific tile is currently occupied by a different stone.
        public boolean isOccupied() {
            return stone != null;
        }

        /**
         * Returns the display symbol according to these rules:
         * - non-playable tiles: "#"
         * - playable tiles with no stone: "U"
         * - playable tiles with a stone from player 1: "1"
         * - playable tiles with a stone from player 2: "2"
         */
        @Override
        public String toString() {
            if (!playable) {
                return "#";
            }
            if (stone == null) {
                return "U";
            }
            Player owner = stone.getOwner();
            return String.valueOf(stone.getOwner().getId());
        }
    }// *** End of Tile Class ***

    private final Tile[][] board;



    public GameBoard() {
        board = new Tile[BOARD_WIDTH][BOARD_HEIGHT];
        for (int x = 0; x < BOARD_WIDTH; x++) {
            for (int y = 0; y < BOARD_HEIGHT; y++) {
                board[x][y] = new Tile(x, y, true);
            }
        }
    }

    public int getWidth() { return BOARD_WIDTH; }
    public int getHeight() { return BOARD_HEIGHT; }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < this.BOARD_WIDTH && y >= 0 && y < this.BOARD_HEIGHT;
    }

    public boolean isValidPosition(Position position) {
        return position != null && isValidPosition(position.x, position.y);
    }


    public Tile getTile(int x, int y) {
        if (!isValidPosition(x, y)) { // Use validation method
            // Consider specific exception or null return depending on desired behavior
            throw new IndexOutOfBoundsException("Invalid coordinates: (" + x + ", " + y + "). Board size is " + BOARD_WIDTH + "x" + BOARD_HEIGHT);
        }
        return board[x][y];
    }

    // This method now correctly calls the implemented getTile(int, int)
    public Tile getTile(Position position) {
        Objects.requireNonNull(position, "Position cannot be null");
        return getTile(position.x, position.y); // Calls the method above
    }

    /**
     * Places a stone on the tile at (x, y) if the tile is playable and unoccupied.
     * Updates the Tile, but assumes stone's internal position
     * will be set elsewhere (maybe while creating stone)
     *
     * @param position The target position
     * @param stone The stone to be set/placed
     * @return true if placement was succesful, false if failed
     */

    public boolean placeStone(Position position, StoneInterface stone) { // CHANGED: Parameter type
        if (!isValidPosition(position)) {
            System.out.println("Placement failed: Position " + position + " is outside the board.");
            return false;
        }
        if (stone == null) {
            System.out.println("Placement failed: Cannot place a null stone.");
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

        // Set the stone on the tile using the interface reference
        tile.setStone(stone);

        // Log placement (can use interface methods)
        System.out.println("Board Log: Stone '" + stone.getName() + "' for Player " + stone.getOwner().getId() + " placed at " + position + ".");

        // IMPORTANT: Consider if this method *should* also call stone.move(position). NOTE to SELF/ TEam

        return true;
    }

    /**
     * Updates display in a grid format by printing required symbols to the console for each tile.
     */

    public void printBoardState() {
        /** TODO: You (Gianni) keep in mind to implement a system to translate Pai-Sho Board (in README) somewhere / maybe in Position
         *
         */

        System.out.println("\n=== Game Board (" + getWidth() + "x" + getHeight() + ") ==="); // Use getters
        System.out.print("   ");
        // Example header using user-friendly coords if implemented (e.g., A-Q)
        for (int x = 0; x < getWidth(); x++) {
            // System.out.printf("%-2s", Position.xToUserChar(x)); // Example
            System.out.printf("%-2d", x); // Current version
        }
        System.out.println();
        System.out.print("  +-");
        for (int x = 0; x < getWidth(); x++) System.out.print("--");
        System.out.println("+");

        for (int y = getHeight() - 1; y >= 0; y--) {
            // Example row label using user-friendly coords (e.g., 1-17)
            // System.out.printf("%-2s| ", Position.yToUserInt(y)); // Example
            System.out.printf("%-2d| ", y); // Current version
            for (int x = 0; x < getWidth(); x++) {
                System.out.print(board[x][y].toString() + " ");
            }
            System.out.println("|");
        }

        System.out.print("  +-");
        for (int x = 0; x < getWidth(); x++) System.out.print("--");
        System.out.println("+");
        System.out.println("Legend: #=Non-Playable, .=Empty, [PlayerID]=Occupied, ?=Unknown Owner");
        System.out.println();
    }

}