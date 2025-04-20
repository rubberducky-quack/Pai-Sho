package game.board;

import game.player.Player;
import game.pieces.StoneInterface;
import game.pieces.StandardStone;
import game.board.Position;
import java.util.Objects;

public class GameBoard {

    public static class Tile {
        private final int x;
        private final int y;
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
    private final int width;
    private final int height;


    public GameBoard(int width, int height) {
        board = new Tile[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                board[x][y] = new Tile(x, y, true);
            }
        }
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < this.width && y >= 0 && y < this.height;
    }

    public boolean isValidPostion(Position position) {
        return position != null && isValidPosition(position.x, position.y);
    }


    public Tile getTile(Position position) {
        Objects.requireNonNull(position, "Position cannot be null");
        return getTile(position.x, position.y);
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
        System.out.println("\n=== Game Board (" + width + "x" + height + ") ===");
        System.out.print("   ");
        for (int x = 0; x < width; x++) System.out.printf("%-2d", x);
        System.out.println();
        System.out.print("  +-");
        for (int x = 0; x < width; x++) System.out.print("--");
        System.out.println("+");

        for (int y = height - 1; y >= 0; y--) {
            System.out.printf("%-2d| ", y);
            for (int x = 0; x < width; x++) {
                System.out.print(board[x][y].toString() + " "); // Tile's toString uses the interface
            }
            System.out.println("|");
        }

        System.out.print("  +-");
        for (int x = 0; x < width; x++) System.out.print("--");
        System.out.println("+");
        System.out.println("Legend: #=Non-Playable, .=Empty, [PlayerID]=Occupied, ?=Unknown");
        System.out.println();
    }

}