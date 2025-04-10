import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;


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

    private final Map<Position, Stone> positions = new HashMap<>();

    public boolean moveStone(Position start, Position goal, Player player) {
        //check for startingposistion is available and owned by player
        if (!isPositionValid(start) || !isPositionOccupied(start)) return false;
        Stone stone = stones.get(start);
        if (!stone.getOwner().equals(player)) return false;

        //check for goalpsosition
        if(!isPositionValid(goal) || isPositionOccupied(goal)) return false;

        //calc required vector for reaching goal position from start position
        int dx = goal.x - start.x;
        int dy = goal.y - start.y;

        //check for legal/illegal move
        if(!isValidVector(dx, dy)) return false;
        //Position position = new Position(start.x, start.y); //nicht ds checke was das heißen soll

        //init movement
        stones.remove(start);
        stone.setPosition(goal);
        stones.put(start, stone);
        return true;
    }

    private boolean isValidVector(int dx, int dy) {
        //max traversable distance (for nor) = 1 length of unit | lu
        //is changable later on
        for (MoveVector vector : MoveVector.values()) {
            if (vector.dx == dx && vector.dy == dy) {
                return true;
            }
        }
        return false;
    }


}
