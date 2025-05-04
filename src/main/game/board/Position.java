package src.main.game.board;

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
     * @param y The internal array y-index/direction (0 to GameBoard.BOARD_HEIGHT - 1)
     * @return A new Position object storing these array indices.
     */
    public static Position fromArrayIndex(int x, int y) {
        return new Position(x, y);
    }

    // --- Getters for Internal Array Indices (as stored in 'x' and 'y') ---

    /**
     * Gets the Internal array x.index stored in this Position object.
     * @return The array x-index
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Internal array y-index stored in this Position object.
     * @return The array y-index
     */
    public int getY() {
        return y;
    }

    // --- Getters for "logical" Coordinates (calculated from stored 'x' and 'y') ---

    /**
     * Calculates and returns the user-facing logical x-coordinate, Center: (0, 0)
     * based on the stored array index 'x'
     * @return Logical/ Coordinatesystem of x-cooordinate part
     */
    public int getLogicalX() {
        return this.x - GameBoard.CENTER_OFFSET;
    }

    /**
     * Calculates and returns the user-facing logical y-coordinate, Center: (0, 0)
     * based on the stored array index 'y'
     * @return Logical/ coordinatesystem of y-coordinate part
     */
    public int getLogicalY() {
        return this.y - GameBoard.CENTER_OFFSET;
    }

    // makes sense later, is for comparison of positions
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Position other = (Position) obj;
        // Comparison is based on the stored array indices (x and y)
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {
        // Hashing is based on the stored array indices (x and y)
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        //Display logical coordinates by default
        return "(" + getLogicalX() + ", " + getLogicalY() + ")";
    }

    /**
     * Returns a striing representation using internal array indices of x and y
     * Format: "[x, y]" array indices representation
     */
    public String toArrayString() {
        return "[" + x + ", " + y + "]";
    }

}
