package src.main.game.board;

//changed from enum to class because it was easier to implement
//represents a vector between two coordinates

//TODO: Might need to delete MoveVector and Coordinate class as they might serev 0 purpose :(

public class MoveVector {
    private final Coordinate start;
    private final Coordinate end;
    
    //method initializes new vector between two coordinates
    public MoveVector(Coordinate start, Coordinate end) {
        this.start = start;
        this.end = end;
    }

    //returns horizontal / x-distance between start and end
    public int getDeltaX() {
        return end.getX() - start.getX();
    }  

    //returns vertical / y-distance between start and end
    public int getDeltaY() {
        return end.getY() - start.getY();
    }

    //returns starting coordinate
    public Coordinate getStart() {
        return start;
    }

    //returns ending coordinate
    public Coordinate getEnd() {
        return end;
    }

    //returns string representation of vector
    @Override
    public String toString() {
        return "Vector from " + start + " to " + end + " (" + getDeltaX() + ", " + getDeltaY() + ")";
    }    

} 