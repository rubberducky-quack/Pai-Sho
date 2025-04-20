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
            //this.owner = owner;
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
        public StandardStone getStone() {
            return stone;
        }
        public void setStone(StandardStone stone) {
            this.stone = stone;
        }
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
    }
    private final Tile[][] board;

    /**
     * constructs a 17x17 board. By default, all tiles are playable.
     * @param width = 17
     * @param height = 17
     */

    public GameBoard(int width, int height) {
        board = new Tile[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                board[x][y] = new Tile(x, y, true);
            }
        }
    }

    public Tile getTile(int x, int y) {
        if (x < 0 || x >= board.length || y < 0 || y >= board[0].length) {
            throw new IndexOutOfBoundsException("Invalid coordinates: (" + x + ", " + y + ")");
        }
        return board[x][y];
    }

    /**
     * Places a stone on the tile at (x, y) if the tile is playable and unoccupied.
     */

    public boolean placeStone(Position position, StandardStone stone) {
        Tile tile = getTile(position.x, position.y);
        if (!tile.isPlayable() || tile.isOccupied()) {
            System.out.println("Tile (" + position.x + ", " + position.y + ") is not playable or already occupied.");
            return false;
        }
        tile.setStone(stone);
        System.out.println("Stone placed at (" + position.x + ", " + position.y + ").");
        return true;
    }

    /**
     * Updates display in a grid format by printing required symbols to the console for each tile.
     */

    public void printBoardState() {
        System.out.println("=== Game Board ===");
        for (int y = board[0].length - 1; y >= 0; y--) {
            for (int x = 0; x < board.length; x++) {
                System.out.print(board[x][y].toString() + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

}