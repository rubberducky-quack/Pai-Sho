package game.board;

import java.util.Objects;

public class Position {
    /**
     * x/y here represent HERE only their Array indices respectively (i.e. 0 to GameBoard.BOARD_WIDTH - 1)
     * NOT "logical" / coordinate-system identifier
     */
    public final int x;
    public final int y;

    // Private constructor to enforce creation via factory methods.
    // !!! TAKES ARRAY INDICES !!!
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // --- Factory Method: Create Position from Internal Array Indices ---

    /**
     * Creates a Position object using internal array indices.
     * @param x The internal array x-index/direction (0 to GameBoard.BOARD_WIDTH - 1)
     * @param y The internal array y-index/direction
     * @return
     */
    public static Position of(int x, int y) {
        return new Position(x, y);
    }

    //makes sense later, is for comparison of positions
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Position other = (Position) obj;
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
