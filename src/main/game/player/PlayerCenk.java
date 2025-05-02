package src.main.game.player;

import src.main.game.board.GameBoard;
import src.main.game.pieces.StandardStone;
import src.main.game.pieces.AbstractStone;
import src.main.game.board.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import src.main.game.engine.game_loop.turns.MovementController;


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
        if (playername == null || playername.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be null or empty.");
        }
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Player color cannot be null or empty.");
        }
        this.playername = playername.trim();
        this.color = color.trim();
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

    // now doesn't throw faulty IllegalArgExc
    public void setHarmonyCount(int harmonyCount) {
        if (harmonyCount < 0) {
            throw new IllegalArgumentException("Harmony count must be non-negative");
        }
        this.harmonyCount = harmonyCount;
    }

    public void addStone(AbstractStone stone) {
        stones.add(stone);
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

    /**
     * Places a stone on the board via the GameBoard.
     * This method assumes the stone belongs to the player and is unplaced.
     * GameBoard handles tile validity checks.
     */
    public boolean placeStoneOnBoard(AbstractStone stone, Position position, GameBoard board) {
        Objects.requireNonNull(stone, "Stone cannot be null for placement.");
        Objects.requireNonNull(position, "Position cannot be null for placement.");
        Objects.requireNonNull(board, "GameBoard cannot be null for placement.");

        // Check ownership (redundant if called correctly, but safe)
        if (!this.stones.contains(stone) || !stone.getOwner().equals(this)) {
            System.err.println("Placement Error (PlayerCenk): Stone " + stone.getName() + " does not belong to " + this.playername);
            return false;
        }
        if (stone.isPlacedOnBoard()) {
            System.err.println("Placement Error (PlayerCenk): Stone " + stone.getName() + " is already placed.");
            return false;
        }

        // Delegate actual placement and board update to GameBoard
        return board.placeStone(position, stone);
    }

    /**
     * Moves a stone on the board via the MovementController.
     * Performs initial check for stone ownership.
     * MovementController handles detailed validation and board updates.
     */
    public boolean moveStoneWithController(Position startPosition, Position endPosition, GameBoard board, MovementController movementController) {
        Objects.requireNonNull(startPosition, "Start position cannot be null for move.");
        Objects.requireNonNull(endPosition, "End position cannot be null for move.");
        Objects.requireNonNull(board, "GameBoard cannot be null for move.");
        Objects.requireNonNull(movementController, "MovementController cannot be null for move.");

        // Verify ownership *before* calling the controller
        if (!board.isValidPosition(startPosition)) {
            System.err.println("Move Error (PlayerCenk): Invalid start position " + startPosition);
            return false;
        }
        AbstractStone stoneToMove = board.getTile(startPosition).getStone();
        if (stoneToMove == null) {
            System.err.println("Move Error (PlayerCenk): No stone at start position " + startPosition);
            return false;
        }
        if (!stoneToMove.getOwner().equals(this)) {
            System.err.println("Move Error (PlayerCenk): Player " + playername + " does not own stone at " + startPosition);
            return false;
        }

        // Delegate move execution to the controller
        return movementController.movePiece(board, startPosition, endPosition, this);
    }

    // --- Overrides ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PlayerCenk that = (PlayerCenk) o;
        return id == that.id; // ID is the defining factor
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Player %d [%s, %s, Harmonies: %d]", id, playername, color, harmonyCount);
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


}