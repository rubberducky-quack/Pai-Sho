import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects; //for hashCode()



public class GameBoard {

    private final int sizeX;
    private final int sizeY;
    private final Set<Position> occupiedPositions = new HashSet<>();
    private final Set<Position> playableArea = new HashSet<>();

    public GameBoard(int sizeX, int sizeY) {
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        initializePlayableArea();
    }
    private void initializePlayableArea() {
        //hier logik für rundes Feld
        int centerX = sizeX / 2;
        int centerY = sizeY / 2;
        double radius = Math.min(sizeX, sizeY);
        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {
                //calc distance in respect to middle
                double dx = x - centerX;
                double dy = y - centerY;
                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance <= radius) {
                    playableArea.add(new Position(x, y));
                }
            }
        }
    }

    public boolean isPositionValid(Position position) {
        return playableArea.contains(position);
    }

    public boolean isPositionOccupied(Position position) {
        return occupiedPositions.contains(position);
    }

    public boolean placeStone(Position position) {
        if (!isPositionValid(position) || isPositionOccupied(position)) {
            return false;
        }
        occupiedPositions.add(position);
        return true;
    }



}
