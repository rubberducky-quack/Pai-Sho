package player_package;

public class Player {
    private String name;
    private String color;  // e.g. "Red", "Blue", etc.
    // other fields like score, ID, etc.

    // Constructor for player_package.Player
    public Player(String name, String color) {
        this.name = name;
        this.color = color;
        // initialize other fields as required
    }

    // Optional: Constructor for players who do not select a color
    public Player(String name) {
        this(name, null);
    }

    // Getters and setters as needed
    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Additional methods (score management, etc.) can be added here.
}
