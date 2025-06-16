package game.ruleset.harmony_check;

import game.board.GameBoard;
import game.board.Position;
import game.pieces.AbstractStone;
import game.player.PlayerCenk;

import java.util.*; // Import Set and HashSet

/**
 * The HarmonyChecker class provides functionality to determine harmony between pieces
 * on a GameBoard for a specific player. Harmony is defined based on certain rules
 * such as distance, adjacency, or other src.main.game mechanics.
 * This class is responsible for calculating the harmony count for a player's stones
 * on the board and checking specific harmony-related conditions.
 */
public class HarmonyChecker {

    // --- Config of Harmony Rules ---
    // xxx for now harm_distance random nr of 2
    //  simple rule for base (line) harmony
    private static final int HARMONY_DISTANCE = 2;

    /**
     *
     * @param gameBoard state
     * @param player whose harmonies will be counted/ tracked
     * @return calculates current Harmony score
     */
    public static int calculateCurrentSimpleHarmonies(GameBoard gameBoard, PlayerCenk player) {
        List<Position> ownedStones = getAllPositionsOfPlayer(gameBoard, player);
        int harmonyCount = 0;
        Set<Integer> countedPairs = new HashSet<>();

        for (int i = 0; i < ownedStones.size(); i++) {
            for (int j = i + 1; j < ownedStones.size(); j++) {
                Position posA = ownedStones.get(i);
                Position posB = ownedStones.get(j);
                int pairHash = createPairHash(posA, posB);

                if (!countedPairs.contains(pairHash) && isSimpleHarmonyPair(posA, posB)) {
                    if (!isLineBetweenPointsBlocked(gameBoard, posA, posB, player)) {
                        harmonyCount++;
                        countedPairs.add(pairHash);
                        System.out.println("HarmonyChecker Log: Harmony detected between " + posA + " and " + posB + " for " + player.getPlayername());
                    } else {
                        System.out.println("HarmonyChecker Log: Harmony between " + posA + " and " + posB + " is BLOCKED.");
                    }
                }
            }
        }
        return harmonyCount;
    }

    /**
     * checks if two pos form harmony pair todo if a harmony requires more stones in line allignment, this needs to be changed
     * @param a Position of Object a
     * @param b Position of Object b
     * @return Harmony
     */

    private static boolean isSimpleHarmonyPair(Position a, Position b) {
        // todo check where this logic is best to be used, as it appears in multiple classes separately
        int dx = Math.abs(a.getX() - b.getX());
        int dy = Math.abs(a.getY() - b.getY());
        return (dx + dy == HARMONY_DISTANCE);
    }

    /**
     *
     * @param gameBoard gameboard
     * @param player player in question
     * @return a list of position objects where the player has stones
     */

    private static List<Position> getAllPositionsOfPlayer(GameBoard gameBoard, PlayerCenk player) {
        List<Position> result = new ArrayList<>();
        for (int x = 0; x < gameBoard.getWidth(); x++) {
            for (int y = 0; y < gameBoard.getHeight(); y++) {
                // create current position using array indices
                Position currentPos = new Position(x, y);
                if (gameBoard.isValidPosition(currentPos)) {
                    // getTile handles in/out bounds check
                    AbstractStone stone = gameBoard.getTile(currentPos).getStone();
                    if (stone != null && stone.getOwner().equals(player)) {
                        result.add(currentPos);
                    }
                }
            }
        }
        return result;
    }

    /**
     * checks if group of 4 stones of player form a square/ circle
     * @param board gameboard
     * @param player player to chck for circle-point
     * @return is true if any of players stones form circle, false otherwise
     */

    public static boolean checkHarmonyCircle(GameBoard board, PlayerCenk player) {
        List<Position> owned = getAllPositionsOfPlayer(board, player);
        if (owned.size() < 4) return false;

        for (int i = 0; i < owned.size(); i++) {
            for (int j = i + 1; j < owned.size(); j++) {
                for (int k = j + 1; k < owned.size(); k++) {
                    for (int l = k + 1; l < owned.size(); l++) {
                        Position p1 = owned.get(i), p2 = owned.get(j),
                                p3 = owned.get(k), p4 = owned.get(l);
                        if (formsRectangle(p1, p2, p3, p4) && !isLineBlocked(board, p1, p2, p3, p4, player)) {
                            System.out.println("Harmony Circle valid! Stones: " + p1 + ", " + p2 + ", " + p3 + ", " + p4);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    private static boolean isLineBlocked(GameBoard board, Position p1, Position p2, Position p3, Position p4, PlayerCenk player) {
        return isLineBetweenPointsBlocked(board, p1, p2, player) ||
                isLineBetweenPointsBlocked(board, p2, p4, player) ||
                isLineBetweenPointsBlocked(board, p4, p3, player) ||
                isLineBetweenPointsBlocked(board, p3, p1, player);
    }
    private static boolean isLineBetweenPointsBlocked(GameBoard board, Position start, Position end, PlayerCenk player) {
        if (start.getX() == end.getX()) { // Vertikale Linie
            int yMin = Math.min(start.getY(), end.getY());
            int yMax = Math.max(start.getY(), end.getY());
            for (int y = yMin + 1; y < yMax; y++) {
                Position pos = new Position(start.getX(), y);
                if (isOpponentStoneAt(board, pos, player)) {
                    System.out.println("Blocked at vertical line: " + pos);
                    return true;
                }
            }
        } else if (start.getY() == end.getY()) { // Horizontale Linie
            int xMin = Math.min(start.getX(), end.getX());
            int xMax = Math.max(start.getX(), end.getX());
            for (int x = xMin + 1; x < xMax; x++) {
                Position pos = new Position(x, start.getY());
                if (isOpponentStoneAt(board, pos, player)) {
                    System.out.println("Blocked at horizontal line: " + pos);
                    return true;
                }
            }
        }
        return false;
    }
    private static boolean isOpponentStoneAt(GameBoard board, Position pos, PlayerCenk player) {
        AbstractStone stone = board.getTile(pos).getStone();
        return stone != null && !stone.getOwner().equals(player);
    }

    /**
     * Checks if 4 positions form a rectangle aligned with the axes.
     * Assumes positions are distinct.
     * Logic: Find min/max x/y. Check if all 4 points are corners of the bounding box.
     * Ensure width and height are non-zero.
     * @param a posistion 1
     * @param b position 2
     * @param c position 3
     * @param d posotion 4
     * @return true if a circle is formed
     */
    private static boolean formsRectangle(Position a, Position b, Position c, Position d) {

        // using Set to easily check for 4 corners later
        Set<Position> points = new HashSet<>(Arrays.asList(a, b, c, d));
        if (points.size() != 4) return false; // is for distinct points

        // get array indices for calcilation
        int[] xs = {a.getX(), b.getX(), c.getX(), d.getX()};
        int[] ys = {a.getY(), b.getY(), c.getY(), d.getY()};

        // find bounding box
        int minX = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE, maxY = Integer.MIN_VALUE;
        for (int x : xs) { minX = Math.min(minX, x); maxX = Math.max(maxX, x); }
        for (int y : ys) { minY = Math.min(minY, y); maxY = Math.max(maxY, y); }

        // check for faulty circle
        if (minX == maxX || minY == maxY) { return false; }

        // check if 4 corners are present
        // Check if the 4 expected corner positions exist in the input set
        Position corner1 = Position.fromArrayIndex(minX, minY);
        Position corner2 = Position.fromArrayIndex(maxX, minY);
        Position corner3 = Position.fromArrayIndex(minX, maxY);
        Position corner4 = Position.fromArrayIndex(maxX, maxY);

        return points.contains(corner1) && points.contains(corner2) &&
                points.contains(corner3) && points.contains(corner4);

    }


    /**
     *
     * creates hash code for a pair of positions, order doesn't matter
     *
     * @param p1 first position
     * @param p2 second posiiton
     * @return inteeger hash code representing a pair
     */
    private static int createPairHash(Position p1, Position p2) {
        // Ensures consistent order for hashing
        if (p1.hashCode() > p2.hashCode()) {
            Position temp = p1;
            p1 = p2;
            p2 = temp;
        }
        // Combine the hash codes
        return Objects.hash(p1, p2);
    }
}
