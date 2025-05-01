package game.player;

import game.board.GameBoard;
import game.pieces.StandardStone;
import game.pieces.AbstractStone;
import game.board.Position;
import java.util.ArrayList;
import java.util.List;


public class PlayerCenk {
    private final String playername;
    private final String color;
    private final int id;
    private final List<AbstractStone> stones;
    private int harmonyCount;
    private static int nextID = 1;

    /**
     * Constructs a new Player with 10 StandardStones.
     *
     * @param playername  The name of the player.
     * @param color The color of the player's stones.
     */
    public PlayerCenk(String playername, String color) {
        this.playername = playername;
        this.color = color;
        this.id = nextID++;
        this.stones = new ArrayList<>();
        this.harmonyCount = 0;
        initializeStones();
    }

    private void initializeStones() {
        for (int i = 0; i < 10; i++) {
            stones.add(new StandardStone(this, "StandardStone-"+ (i + 1), color));
        }
        // TODO: Add 10 special stones if needed in the future
    }

    public String getPlayername() {
        return playername;
    }

    public String getColor() {
        return color;
    }

    public int getID() { return id; }

    public List<AbstractStone> getStones() {
        return stones;
    }

    public int getHarmonyCount() {
        return harmonyCount;
    }

    public void setHarmonyCount(int harmonyCount) {
        if (harmonyCount < 0) {
            this.harmonyCount = harmonyCount;
        } else {
            throw new IllegalArgumentException("Harmony count must be non-negative");
            // or System.err.println("Harmony count must be non-negative");
        }
    }

    public void addStone(AbstractStone stone) {
        stones.add(stone);
    }

    // xxx changed placeStone to be boolean
    // uses new stone for board
    public boolean placeStone(AbstractStone stone, Position position, GameBoard board) {
        if (!stones.contains(stone)) {
            throw new IllegalArgumentException("Stone does not belong to this player.");
        }

        if (board.isOccupied(position)) {
            throw new IllegalArgumentException("Position bereits belegt");
        }
        stone.setPosition(position);
        //board.placeStone(stone, position); // Falls Board die Positionen verwaltet
        return false;
    }

    /**
     * Moves a stone to a new position following Pai Sho rules.
     *
     * @param stone       The stone to move.
     * @param newPosition The target position.
     * @throws IllegalArgumentException if the move is invalid.
     */
    // moves existing stone on board
    public void moveStone(AbstractStone stone, Position newPosition) {
        // Prüfe, ob der Stein dem Spieler gehört
        if (!stones.contains(stone)) {
            throw new IllegalArgumentException("Stone does not belong to this player.");
        }

        // Prüfe, ob der Stein bereits platziert ist
        Position currentPosition = stone.getPosition();
        if (currentPosition == null) {
            throw new IllegalArgumentException("Stone is not placed on the board.");
        }


        if (currentPosition.equals(newPosition)) {
            throw new IllegalArgumentException("Stein kann nicht auf seine aktuelle Position bewegt werden");
        }

        // Prüfe Pai-Sho-Bewegungsregeln: Nur 1 Feld orthogonal
        if (!isValidPaiShoMove(currentPosition, newPosition)) {
            throw new IllegalArgumentException("Invalid move: Stones can only move 1 field orthogonally.");
        }

        // Bewegung durchführen
        stone.setPosition(newPosition);
    }

    /**
     * Checks if a move is valid in Pai Sho (1 field orthogonally).
     *
     * @param from Current position of the stone.
     * @param to   Target position.
     * @return true if the move is valid.
     */

    private boolean isValidPaiShoMove(Position from, Position to) {
        int dx = Math.abs(from.getX() - to.getX());
        int dy = Math.abs(from.getY() - to.getY());

        // Bewegung nur horizontal/vertikal und genau 1 Feld
        return (dx == 1 && dy == 0) || (dx == 0 && dy == 1);
    }

    // fixme is for easier consolefrend implementation may be deleted if a better move/placestones exist
    public AbstractStone getFirstUnplacedStone() {
        for (AbstractStone stone : stones) {
            if (!stone.isPlacedOnBoard()) {
                return stone;
            }
        }
        return null;
    }
}
