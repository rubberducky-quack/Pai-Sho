package game.persistence;

        import game.board.GameBoard;
        import game.player.PlayerCenk;
        import game.board.Position;
        import game.pieces.AbstractStone;


        import java.io.Serial;
        import java.io.Serializable;
        import java.util.List;
        import java.util.ArrayList;


/**
 * Represents the full state of an ongoing game.
 * Used for saving and loading game sessions.
 */
public class GameState implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private GameBoard board;
    private List<PlayerCenk> players;
    private int currentPlayerIndex;
    private transient Position lastPlacedPosition;
    private transient Position lastMovedFrom;
    private transient Position lastMovedTo;
    private transient AbstractStone lastModifiedStone;

    // New List for Viewers
    private transient List<GameObserver> observers = new ArrayList<>();

    // New List for Viewers
    private transient List<GameObserver> observers = new ArrayList<>();

    /**
     * No-arg constructor required for Jackson deserialization.
     */
    public GameState() {
    }

    /**
     * Constructs a GameState with all necessary game components.
     *
     * @param board              The game board.
     * @param players            The list of players.
     * @param currentPlayerIndex The index of the current player.
     */
    public GameState(GameBoard board, List<PlayerCenk> players, int currentPlayerIndex) {
        this.board = board;
        this.players = players;
        this.currentPlayerIndex = currentPlayerIndex;
    }

    public GameBoard getBoard() {
        return board;
    }

    public List<PlayerCenk> getPlayers() {
        return players;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public void setBoard(GameBoard board) {
        this.board = board;
    }

    public void setPlayers(List<PlayerCenk> players) {
        this.players = players;
    }

    public void setCurrentPlayerIndex(int currentPlayerIndex) {
        this.currentPlayerIndex = currentPlayerIndex;
    }
    public void setLastPlacedPosition(Position lastPlacedPosition) {
        this.lastPlacedPosition = lastPlacedPosition;
    }
    public Position getLastPlacedPosition() {
        return lastPlacedPosition;
    }
    public void setLastMovedFrom(Position pos) {
        this.lastMovedFrom = pos;
    }

    public void setLastMovedTo(Position pos) {
        this.lastMovedTo = pos;
    }

    public Position getLastMovedFrom() {
        return lastMovedFrom;
    }

    public Position getLastMovedTo() {
        return lastMovedTo;
    }
    public void setLastModifiedStone(AbstractStone stone) {
        this.lastModifiedStone = stone;
    }
    // ✅ GETTER für Spezialstein (wird z. B. im SpectatorView verwendet)
    public AbstractStone getLastModifiedStone() {
        return lastModifiedStone;
    }

    // Method for Viewerview
    public void registerObserver(GameObserver observer) {
        if (observers == null) observers = new ArrayList<>();
        observers.add(observer);
    }

    public void removeObserver(GameObserver observer) {
        if (observers != null) {
            observers.remove(observer);
        }
    }

    public void notifyObservers() {
        if (observers != null) {
            for (GameObserver observer : observers) {
                observer.onGameStateChanged(this);
            }
        }
    }

}