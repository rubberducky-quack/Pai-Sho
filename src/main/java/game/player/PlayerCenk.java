package game.player;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import game.board.GameBoard;
import game.pieces.*;
import game.persistence.GameState;
import game.board.Position;
import game.engine.game_loop.turns.MovementController;
import game.engine.game_loop.GameMode;

import java.io.Serial;
import java.io.Serializable;
import java.util.*;

public class PlayerCenk implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String playername;
    private final String color;
    private final int id;

    @JsonManagedReference
    private final List<AbstractStone> stones;

    private int harmonyCount;
    private static int nextID = 1;

    private final GameMode gameMode;

    /**
     * Default constructor for Jackson. Sets default values.
     */
    public PlayerCenk() {
        this.playername = "Unnamed";
        this.color = "None";
        this.id = nextID++;
        this.stones = new ArrayList<>();
        this.harmonyCount = 0;
        this.gameMode = GameMode.NORMAL;
    }

    /**
     * Constructs a new Player with 10 StandardStones.
     *
     * @param playername The name of the player.
     * @param color      The color of the player's stones.
     * @param gameMode   The chosen GameMode
     */
    @JsonCreator
    public PlayerCenk(@JsonProperty("playername") String playername,
                      @JsonProperty("color") String color,
                      @JsonProperty("gameMode") GameMode gameMode) {
        if (playername == null || playername.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be null or empty.");
        }
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Player color cannot be null or empty.");
        }


        if (gameMode == null) {
            gameMode = GameMode.NORMAL;
        }

        this.playername = playername.trim();
        this.color = color.trim();
        this.id = nextID++;
        this.stones = new ArrayList<>();
        this.harmonyCount = 0;
        this.gameMode = gameMode;
        initializeStones();
    }


    /**
     * Initializes 10 standard stones for the player.
     */
    private void initializeStones() {
        switch (this.gameMode) {
            case NORMAL:
            case BLITZ:
                for (int i = 0; i < 10; i++) {
                    stones.add(new StandardStone(this, "StandardStone-" + (i + 1), color));
                }
                break;
            case RANDOM_MODE:
                List<Class<? extends AbstractStone>> specialStoneClasses = Arrays.asList(
                        RockStone.class,
                        RoseStone.class,
                        LilienStone.class,
                        JasminStone.class,
                        ChrysanthemumStone.class
                );
                Collections.shuffle(specialStoneClasses);
                for (int i = 0; i < 3; i++) {
                    Class<? extends AbstractStone> specialStoneClass = specialStoneClasses.get(i);
                    String typeName = specialStoneClass.getSimpleName();
                    String stoneName = typeName + '-' + (i + 1);
                    try {
                        AbstractStone special = specialStoneClass
                                .getConstructor(PlayerCenk.class, String.class, String.class)
                                .newInstance(this, stoneName, color);
                        stones.add(special);
                    } catch (Exception e) {
                        // if everything works as intended this code shall never be tapped into
                        throw new RuntimeException("Could not instantiate special stone " + typeName);
                    }
                }
                int stdCountStart = 1;
                for (int i = 0; i < 7; i++) {
                    stones.add(new StandardStone(this, "StandardStone-" + (stdCountStart + i), color));
                }
                break;

            default:
                // Fallback to ten standard stones if somehow another enum got passed todo add loop to reenter selection and display invalid input or such
                for (int i = 0; i < 10; i++) {
                    stones.add(new StandardStone(this, "StandardStone-" + (i + 1), color));
                }
                break;

        }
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

    public boolean placeStoneOnBoard(AbstractStone stone, Position position, GameBoard board, GameState state) {
        Objects.requireNonNull(stone, "Stone cannot be null for placement.");
        Objects.requireNonNull(position, "Position cannot be null for placement.");
        Objects.requireNonNull(board, "GameBoard cannot be null for placement.");
        Objects.requireNonNull(state, "State cannot be null for placement");

        // Ownership & unplaced checks
        if (!this.stones.contains(stone) || !stone.getOwner().equals(this)) {
            System.err.println("Placement Error: " + stone.getName() + " does not belong to " + this.playername);
            return false;
        }
        if (stone.isPlacedOnBoard()) {
            System.err.println("Placement Error: Stone " + stone.getName() + " is already placed.");
            return false;
        }

        // Delegate to GameBoard
        boolean success = board.placeStone(position, stone);
        if (success) {
            // Update game state with last modified stone
            state.setLastModifiedStone(stone);
        }
        return success;
    }

    /**
     * Moves a stone on the board via the MovementController.
     * Performs initial check for stone ownership.
     * MovementController handles detailed validation and board updates.
     */
    public boolean moveStoneWithController(Position startPosition, Position endPosition, GameBoard board, MovementController movementController, GameState state) {
        Objects.requireNonNull(startPosition, "Start position cannot be null for move.");
        Objects.requireNonNull(endPosition, "End position cannot be null for move.");
        Objects.requireNonNull(board, "GameBoard cannot be null for move.");
        Objects.requireNonNull(movementController, "MovementController cannot be null for move.");
        Objects.requireNonNull(state, "State cannot be null");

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


        return true;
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