package game_board_movement;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import player_package.Player;
import SteineCenk.*;
import game_board_movement.Position;

public class GameBoard {
    public static class Tile {
        private final int x;
        private final int y;
        //private final Player owner;
        private boolean playable;
        private Stone stone;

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
        public Stone getStone() {
            return stone;
        }
        public void setStone(Stone stone) {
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
            int owner = stone.getOwner();
            return owner == 1 ? "1" : owner == 2 ? "2" : "U";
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

    public boolean placeStone(Position position, Stone stone) {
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