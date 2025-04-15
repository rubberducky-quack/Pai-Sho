package game_board_movement;

public enum MoveVector {
    //all directions in respects to center of coordinate system
    NORTH(0, -1),
    NORTHEAST(1, -1),
    EAST(1,0),
    SOUTHEAST(1, 1),
    SOUTH(0, 1),
    WEST(-1, 0),
    NORTHWEST(-1, -1);

    //value storing move values in x/y direction each
    public final int dx;
    public final int dy;

    //assigning vals for directional movement
    MoveVector(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

}
