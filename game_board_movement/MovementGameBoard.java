package game_board_movement;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import player_package.Player;
import SteineCenk.*;
import game_board_movement.Position;

public class GameBoard {

    private final int sizeX;
    private final int sizeY;
    private final Set<Position> occupiedPositions = new HashSet<>();
    private final Set<Position> playableArea = new HashSet<>();

    // This map keeps track of stones on the board according to their positions.
    private final Map<Position, defaultStone> positions = new HashMap<>();

    public GameBoard(int sizeX, int sizeY) {
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        initializePlayableArea();
    }

    private void initializePlayableArea() {
        // For a “round” field, we mark positions within a certain radius as playable.
        int centerX = sizeX / 2;
        int centerY = sizeY / 2;
        double radius = Math.min(sizeX, sizeY);  // You could change this to adjust the playable region.
        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {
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

    public boolean placeStone(Position position, defaultStone stone) {
        if (!isPositionValid(position) || isPositionOccupied(position)) {
            return false;
        }
        occupiedPositions.add(position);
        stone.moveStone(position);
        positions.put(position, stone);
        return true;
    }

    /**
     * Attempts to move a stone from a starting position to the goal.
     * This movement uses “square” logic: if the move is not purely horizontal or vertical,
     * then the move will first proceed horizontally (from start.x to goal.x at the start.y level)
     * and then vertically (from the intermediate position to the goal.y).
     *
     * @param start  the starting position of the stone
     * @param goal   the target position
     * @param player the player who is moving the stone
     * @return true if the move is legal and executed; false otherwise
     */
    public boolean moveStone(Position start, Position goal, Player player) {
        // Check that the starting position is valid and occupied.
        if (!isPositionValid(start) || !isPositionOccupied(start)) {
            return false;
        }

        Stone stone = positions.get(start);
        // Check that the stone at 'start' belongs to the moving player.
        if (!stone.getOwner().equals(player)) {
            return false;
        }

        // Check that the goal is within playable area and not already occupied.
        if (!isPositionValid(goal) || isPositionOccupied(goal)) {
            return false;
        }

        // Determine the move path.
        // If moving strictly horizontally or vertically, the path is a straight line.
        // Otherwise, break the move into two segments:
        //   1. Horizontal movement from start to intermediate.
        //   2. Vertical movement from intermediate to goal.
        if (start.x != goal.x && start.y != goal.y) {
            // Composite move: horizontal leg then vertical leg.
            Position intermediate = new Position(goal.x, start.y);

            // Check that the intermediate cell is valid.
            if (!isPositionValid(intermediate)) {
                return false;
            }

            // Check that the horizontal leg (start -> intermediate) is clear.
            if (!isPathClear(start, intermediate, true)) {
                return false;
            }

            // Check that the vertical leg (intermediate -> goal) is clear.
            if (!isPathClear(intermediate, goal, false)) {
                return false;
            }
        } else {
            // Straight-line move: either horizontal or vertical.
            if (start.x == goal.x) { // vertical move
                if (!isPathClear(start, goal, false)) {
                    return false;
                }
            } else { // horizontal move
                if (!isPathClear(start, goal, true)) {
                    return false;
                }
            }
        }

        // Remove stone from the old position.
        positions.remove(start);
        occupiedPositions.remove(start);

        // Update stone’s position.
        stone.setPosition(goal);
        // Place stone at the new position.
        positions.put(goal, stone);
        occupiedPositions.add(goal);

        return true;
    }

    /**
     * Checks that all intermediate positions between start and end (exclusive) in a straight line are clear.
     *
     * @param start      the starting position (included)
     * @param end        the ending position (excluded)
     * @param horizontal if true, we check along the x-axis; if false, along the y-axis.
     * @return true if every intermediate position is within playable area and unoccupied.
     */
    private boolean isPathClear(Position start, Position end, boolean horizontal) {
        if (horizontal) {
            int step = (end.x > start.x) ? 1 : -1;
            for (int x = start.x + step; x != end.x; x += step) {
                Position p = new Position(x, start.y);
                if (!isPositionValid(p) || isPositionOccupied(p)) {
                    return false;
                }
            }
        } else {
            int step = (end.y > start.y) ? 1 : -1;
            for (int y = start.y + step; y != end.y; y += step) {
                Position p = new Position(start.x, y);
                if (!isPositionValid(p) || isPositionOccupied(p)) {
                    return false;
                }
            }
        }
        return true;
    }

    // The old isValidVector method is no longer necessary since the composite path-check replaces it.
}
