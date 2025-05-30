package src.main.game.board;

//class for 2D coordinates with x and y values 
//provides methods for accessing and comparing x and y values
//used in game_board_movement

//TODO: Might need to delete MoveVector and Coordinate class as they might serev 0 purpose :(

public class Coordinate {
    private final int x;
    private final int y;
    
    //constructor initializes coordinate object x and y values
    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    //getter for x
    public int getX() {
        return x;
    }

    //getter for y
    public int getY() {
        return y;
    }

    //checks if provided object is a coordinate object with same x and y values
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Coordinate other = (Coordinate) obj;
        return x == other.x && y == other.y;
    }

    //returns hash code based on x and y coordinates
    @Override
    public int hashCode() {
        return 31 * x + y;
    }

    //returns string representation of coordinate
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}