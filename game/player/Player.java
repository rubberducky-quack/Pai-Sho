package game.player;
import java.util.Objects;

/**
 * Player class. Immutable fields ensure that once a Player has been created, their name, color etc. cannot be changed.
*/ 

public final class Player {
    private final int id;
    private final String name;
    private final String color;

/**
 * Constructs new Player object
 * 
 * @param id
 * @param name
 * @param color
 */

    public Player(int id,String name, String color) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Player name cannot be null or empty");
        }
        this.id = id;
        this.name = name;
        this.color = color;
    }
        
    /**
     * Constructs Player without assigned color
     * 
     * @param id unique identifier
     * @param name player name
     */

    public Player(int id, String name) {
        this(id, name, null);
    }
    /** @return this player's ID */
    public int getId() {
        return id;
    }
    /** @return this player's name */
    public String getName() {
        return name;
    }
    /** @return this player's color if assigned */
    public String getColor() {
        return color;
    }

    /**
     * Two players are equal if they have the same ID.
     * Ensures stable hashCode for collections use.  
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player)) return false; 
        Player that = (Player) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Useful for logging: includes id, name and color.
     */

    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", color='" + color + '\'' +
                '}';
    }

    public void setHarmonyCount(int harmonies) {
    }
}

