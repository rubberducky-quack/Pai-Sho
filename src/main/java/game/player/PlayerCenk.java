package game.player;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import game.board.GameBoard;
import game.pieces.StandardStone;
import game.pieces.AbstractStone;
import game.board.Position;
import game.engine.game_loop.turns.MovementController;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PlayerCenk implements Serializable {
    private static final long serialVersionUID = 1L;

    private String playername;
    private String color;
    private int id;

    @JsonManagedReference
    private List<AbstractStone> stones;

    private int harmonyCount;
    private static int nextID = 1;

    /**
     * Default constructor for Jackson. Sets default values.
     */
    public PlayerCenk() {
        this.playername = "Unnamed";
        this.color = "None";
        this.id = nextID++;
        this.stones = new ArrayList<>();
        this.harmonyCount = 0;
    }

    /**
     * Constructs a new Player with 10 StandardStones.
     *
     * @param playername The name of the player.
     * @param color      The color of the player's stones.
     */
    @JsonCreator
    public PlayerCenk(@JsonProperty("playername") String playername,
                      @JsonProperty("color") String color) {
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

    /**
     * Initializes 10 standard stones for the player.
     */
    private void initializeStones() {
        for (int i = 0; i < 10; i++) {
            stones.add(new StandardStone(this, "StandardStone-" + (i + 1), color));
        }
        // TODO: Add 10 special stones if needed in the future
    }

    public String getPlayername() {
        return playername;
    }

    public String getColor() {
        return color;
    }

    public int getID() {
        return id;
    }

    public List<AbstractStone> getStones() {
        return stones;
    }

    public int getHarmonyCount() {
        return harmonyCount;
    }

    /**
     * Sets the number of harmonies. Must be non-negative.
     */
    public void setHarmonyCount(int harmonyCount) {
        if (harmonyCount < 0) {
            throw new IllegalArgumentException("Harmony count must be non-negative");
        }
        this.harmonyCount = harmonyCount;
    }

    /**
     * Adds a stone to the player's collection.
     */
    public void addStone(AbstractStone stone) {
        stones.add(stone);
    }

    /**
     * Returns the first unplaced stone from the player's collection.
     */
    @JsonIgnore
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

        if (!this.stones.contains(stone) || !stone.getOwner().equals(this)) {
            System.err.println("Placement Error (PlayerCenk): Stone " + stone.getName() + " does not belong to " + this.playername);
            return false;
        }
        if (stone.isPlacedOnBoard()) {
            System.err.println("Placement Error (PlayerCenk): Stone " + stone.getName() + " is already placed.");
            return false;
        }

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
     * Checks if a move is valid in Pai Sho (exactly one step orthogonally).
     *
     * @param from Current position of the stone.
     * @param to   Target position.
     * @return true if the move is valid.
     */
    private boolean isValidPaiShoMove(Position from, Position to) {
        int dx = Math.abs(from.getX() - to.getX());
        int dy = Math.abs(from.getY() - to.getY());
        return (dx == 1 && dy == 0) || (dx == 0 && dy == 1);
    }
}
