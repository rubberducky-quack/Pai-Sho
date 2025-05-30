package src.main.game.ruleset.harmony_check;

import src.main.game.board.GameBoard;
import src.main.game.board.Position;
import src.main.game.pieces.AbstractStone;
import src.main.game.player.PlayerCenk;

import java.util.ArrayList;
import java.util.List;

public class HarmonyController {
    private int harmonyGoal;          // Number of required harmonies to win
    private int harmonyPoints;        // Harmony points currently collected

    public HarmonyController(int harmonyGoal) {
        this.harmonyGoal = harmonyGoal;
        this.harmonyPoints = 0;
    }

    public void setHarmonyGoal(int goal) {
        this.harmonyGoal = goal;
    }

    public int getHarmonyGoal() {
        return harmonyGoal;
    }

    public int getCurrentHarmonyPoints() {
        return harmonyPoints;
    }

    public void resetHarmonyPoints() {
        harmonyPoints = 0;
    }

    /**
     * Scans all stones owned by the player and checks for harmony pairs.
     * Increases harmony points if harmony is found.
     */
    public boolean checkForNewHarmony(GameBoard board, PlayerCenk player) {
        List<Position> ownedStones = getAllPositionsOfPlayer(board, player);
        boolean harmonyFound = false;

        for (int i = 0; i < ownedStones.size(); i++) {
            for (int j = i + 1; j < ownedStones.size(); j++) {
                Position a = ownedStones.get(i);
                Position b = ownedStones.get(j);

                if (isInHarmony(a, b)) {
                    harmonyPoints++;
                    harmonyFound = true;
                    System.out.println("Harmony detected between " + a + " and " + b);
                }
            }
        }

        return harmonyFound;
    }

    /**
     * Simple harmony rule:
     * Stones are in harmony if they're 2 units apart (non-diagonal).
     */
    private boolean isInHarmony(Position a, Position b) {
        int dx = Math.abs(a.getX() - b.getX());
        int dy = Math.abs(a.getY() - b.getY());
        return (dx + dy == 2);
    }

    /**
     * Finds all board positions where the given player has stones.
     */
    private List<Position> getAllPositionsOfPlayer(GameBoard board, PlayerCenk player) {
        List<Position> result = new ArrayList<>();

        for (int x = 0; x < board.getWidth(); x++) {
            for (int y = 0; y < board.getHeight(); y++) {
                Position pos = new Position(x, y);
                if (board.isValidPosition(pos)) {
                    AbstractStone stone = board.getTile(pos).getStone();
                    if (stone != null && stone.getOwner().equals(player)) {
                        result.add(pos);
                    }
                }
            }
        }

        return result;
    }

    /**
     * Checks whether the player has reached the required number of harmony points.
     */
    public boolean hasAchievedHarmonyGoal() {
        return harmonyPoints >= harmonyGoal;
    }

    /**
     * Checks if a group of 4 stones from the player form a rectangular shape.
     * If true, a "Harmony Circle" is considered completed.
     */
    public boolean checkHarmonyCircle(GameBoard board, PlayerCenk player) {
        List<Position> owned = getAllPositionsOfPlayer(board, player);

        for (Position a : owned) {
            for (Position b : owned) {
                if (a.equals(b)) continue;
                for (Position c : owned) {
                    if (c.equals(a) || c.equals(b)) continue;
                    for (Position d : owned) {
                        if (d.equals(a) || d.equals(b) || d.equals(c)) continue;

                        if (formsRectangle(a, b, c, d)) {
                            System.out.println("Harmony Circle detected! Stones: " + a + ", " + b + ", " + c + ", " + d);
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }

    /**
     * Placeholder logic to check if 4 positions form a rectangle.
     * This can be improved later using vector math or geometry libraries.
     */
    private boolean formsRectangle(Position a, Position b, Position c, Position d) {
        int[] xs = {a.getX(), b.getX(), c.getX(), d.getX()};
        int[] ys = {a.getY(), b.getY(), c.getY(), d.getY()};

        int minX = Math.min(Math.min(xs[0], xs[1]), Math.min(xs[2], xs[3]));
        int maxX = Math.max(Math.max(xs[0], xs[1]), Math.max(xs[2], xs[3]));
        int minY = Math.min(Math.min(ys[0], ys[1]), Math.min(ys[2], ys[3]));
        int maxY = Math.max(Math.max(ys[0], ys[1]), Math.max(ys[2], ys[3]));

        int cornerMatch = 0;
        for (int i = 0; i < 4; i++) {
            boolean onCorner = (xs[i] == minX || xs[i] == maxX) && (ys[i] == minY || ys[i] == maxY);
            if (onCorner) cornerMatch++;
        }

        return cornerMatch == 4;
    }
}

