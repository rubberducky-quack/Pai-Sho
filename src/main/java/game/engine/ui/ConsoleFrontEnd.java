package game.engine.ui;

import game.board.GameBoard;
import game.board.Position;
import game.pieces.*;
import game.player.PlayerCenk;

import java.nio.charset.StandardCharsets;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ConsoleFrontEnd implements FrontendInterface {

    // Only UI-related dependencies - NO GameBoard reference
    private final Scanner scanner;
    private final PlayerCenk player1; // For display purposes only
    private final PlayerCenk player2; // For display purposes only


    // Constants for board display
    private static final String UNPLAYABLE = " # ";
    private static final String UNOCCUPIED = " . ";
    private static final String P1_STONE_FORMAT = "R%d ";
    private static final String P2_STONE_FORMAT = "B%d ";
    private static final String UNDEFINED = " ? ";

    private static final Map<Class<? extends AbstractStone>, String> P1_SYMBOLS =
            Map.of(
                    StandardStone.class, " ○ ",
                    RockStone.class, "🪨 ",
                    LilienStone.class, "🌺 ",
                    ChrysanthemumStone.class, "🌼 ",
                    JasminStone.class, "🌸 ",
                    RoseStone.class, "🌹 "
            );
    private static final Map<Class<? extends AbstractStone>, String> P2_SYMBOLS =
            Map.of(
                    StandardStone.class, " ◌ ",
                    RockStone.class,     "🪵 ",
                    LilienStone.class,     "🌿 ",
                    ChrysanthemumStone.class, "🍂 ",
                    JasminStone.class,  "🍃 ",
                    RoseStone.class,     "🥀 "
            );


    public ConsoleFrontEnd(PlayerCenk player1, PlayerCenk player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    }


// --- Interface Implementation ---

    @Override
    public PlayerActionRequest requestPlayerAction(PlayerCenk currentPlayer) {
        while (true) {
            String action = promptForAction();

            switch (action.toLowerCase()) {
                case "place":
                    List<AbstractStone> unplaced = currentPlayer.getStones()
                            .stream()
                            .filter(s -> !s.isPlacedOnBoard())
                            .toList();
                    if (unplaced.isEmpty()) {
                        displayMessage("No unplaced stones left.");
                        continue;
                    }
                    System.out.println("Choose stone to place: ");
                    for (int i = 0; i < unplaced.size(); i++) {
                        AbstractStone s = unplaced.get(i);

                        String symbol = symbolOf(s, currentPlayer).trim();

                        System.out.printf("  %d: %s %s – unplaced%n",
                                i + 1,
                                symbol,
                                s.getName());
                    }

                    int chosenIndex;
                    while (true) {
                        System.out.printf("Enter stone number (1–%d): ", unplaced.size());
                        String line = scanner.nextLine().trim();
                        try {
                            chosenIndex = Integer.parseInt(line) - 1;
                            if (chosenIndex < 0 || chosenIndex >= unplaced.size()) {
                                System.err.println("Invalid index. Try again.");
                            } else {
                                break;
                            }
                        } catch (NumberFormatException ex) {
                            System.err.println("Not a valid number. Try again.");
                        }
                    }

                    Position targetPosition = promptForPosition("Enter target position");
                    return PlayerActionRequest.place(chosenIndex, targetPosition);

                case "move":
                    Position startPosition = promptForPosition("Enter start position");
                    Position endPosition = promptForPosition("Enter end position");
                    return PlayerActionRequest.move(startPosition, endPosition);

                case "stones":
                    displayPlayerStones(currentPlayer);
                    // Continue loop - this doesn't end the turn
                    break;

                case "quit":
                    return PlayerActionRequest.quit();

                default:
                    displayMessage("Invalid action keyword. Please enter 'place', 'move', 'stones', or 'quit'.");
                    break;
            }
        }
    }

    @Override
    public void displayBoard(GameBoard board) {
        printGameBoardInternal(board);
    }

    @Override
    public void displayScore() {
        System.out.println("\n--- Scoreboard ---");
        System.out.println(player1.getPlayername() + " (ID " + player1.getID() + "): " + player1.getHarmonyCount() + " Harmonies");
        System.out.println(player2.getPlayername() + " (ID " + player2.getID() + "): " + player2.getHarmonyCount() + " Harmonies");
        System.out.println("------------------");
    }

    @Override
    public void displayCurrentPlayerInfo(PlayerCenk player) {
        if (player != null) {
            System.out.println("Current Player: " + player.getPlayername() + " (ID: " + player.getID() + ", Color: " + player.getColor() + ")");
        } else {
            System.out.println("Player information unavailable.");
        }
    }

    @Override
    public void displayMessage(String message) {
        System.out.println(">>> " + message);
    }

    @Override
    public void displayGameOver(String message) {
        System.out.println("\n!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        System.out.println("          GAME OVER");
        System.out.println("  " + message);
        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }


    private void printGameBoardInternal(GameBoard board) {
        if (board == null) {
            System.err.println("Cannot print null game board.");
            return;
        }
        System.out.println("\n=== Game Board (" + board.getWidth() + "x" + board.getHeight() + ") ===");

        // Print top header (Logical X coordinates)
        System.out.print("    ");
        IntStream.range(0, board.getWidth())
                .map(x -> x - GameBoard.CENTER_OFFSET)
                .forEach(logicalX -> System.out.printf("%3d", logicalX));
        System.out.println();

        // Top border
        System.out.print("   +");
        for (int x = 0; x < board.getWidth(); x++) System.out.print("---");
        System.out.println("+");

        // Rows
        for (int y = board.getHeight() - 1; y >= 0; y--) {
            int logicalY = y - GameBoard.CENTER_OFFSET;
            System.out.printf("%3d|", logicalY);

            for (int x = 0; x < board.getWidth(); x++) {
                GameBoard.Tile tile = board.getTile(x, y);
                if (!tile.isPlayable()) {
                    System.out.print(UNPLAYABLE);
                } else {
                    AbstractStone stone = tile.getStone();
                    if (stone == null) {
                        System.out.print(UNOCCUPIED);
                    } else {
                        PlayerCenk owner = stone.getOwner();
                        if (owner == null) {
                            System.out.print(UNDEFINED);
                        } else {
                            System.out.print(symbolOf(stone, owner));
                        }
                    }
                }
            }
            System.out.println("|" + logicalY);
        }

        // Bottom border
        System.out.print("   +");
        for (int x = 0; x < board.getWidth(); x++) System.out.print("---");
        System.out.println("+");

        // Bottom header
        System.out.print("    ");
        for (int x = 0; x < board.getWidth(); x++) {
            int logicalX = x - GameBoard.CENTER_OFFSET;
            System.out.printf("%3d", logicalX);
        }
        System.out.println("\n");

        // Legend
        System.out.println("Legend:");
        System.out.println("  Non-Playable: " + UNPLAYABLE.trim());
        System.out.println("  Empty:       " + UNOCCUPIED.trim());
        System.out.println("  Player 1:    " + playerLegendString(P1_SYMBOLS));
        System.out.println("  Player 2:    " + playerLegendString(P2_SYMBOLS));
        System.out.println("  Unknown:     " + UNDEFINED.trim());
        System.out.println();
    }
    private String symbolOf(AbstractStone stone, PlayerCenk owner) {
        Map<Class<? extends AbstractStone>, String> symbols =
                owner.equals(player1) ? P1_SYMBOLS : P2_SYMBOLS;
        return symbols.getOrDefault(stone.getClass(), UNDEFINED);
    }


    private String playerLegendString(Map<Class<? extends AbstractStone>, String> symbols) {
        return symbols.values().stream().reduce((a, b) -> a + b).orElse("");
    }


    private String promptForAction() {
        System.out.print("Enter action (place / move / stones / quit): ");
        return scanner.nextLine().trim().toLowerCase();
    }

    private Position promptForPosition(String promptMessage) {
        Position position = null;
        while (position == null) {
            System.out.print(promptMessage + " (enter logical x y, e.g., '0 8'): ");
            try {
                String line = scanner.nextLine().trim();
                String[] parts = line.split("\\s+");
                if (parts.length != 2) {
                    throw new InputMismatchException("Expected two numbers separated by space.");
                }
                int logicalX = Integer.parseInt(parts[0]);
                int logicalY = Integer.parseInt(parts[1]);

                // Basic range validation using GameBoard constants (only UI responsibility)
                if (logicalX < -GameBoard.CENTER_OFFSET || logicalX > GameBoard.CENTER_OFFSET ||
                        logicalY < -GameBoard.CENTER_OFFSET || logicalY > GameBoard.CENTER_OFFSET) {
                    System.err.println("Error: Coordinates out of range [-" + GameBoard.CENTER_OFFSET + ".." + GameBoard.CENTER_OFFSET + "].");
                    continue;
                }

                int arrayX = logicalX + GameBoard.CENTER_OFFSET;
                int arrayY = logicalY + GameBoard.CENTER_OFFSET;
                position = Position.fromArrayIndex(arrayX, arrayY);

            } catch (NumberFormatException e) {
                System.err.println("Invalid input: Please enter numbers only for coordinates.");
            } catch (InputMismatchException e) {
                System.err.println("Invalid input format: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An error occurred during input: " + e.getMessage());
            }
        }
        return position;
    }

    private void displayPlayerStones(PlayerCenk player) {
        System.out.println("\n--- Stones for " + player.getPlayername() + " ---");
        List<AbstractStone> stones = player.getStones();
        if (stones.isEmpty()) {
            System.out.println("No stones available.");
        } else {
            int unplacedCount = 0;
            for (AbstractStone stone : stones) {
                String status = stone.isPlacedOnBoard() ? "Placed at " + stone.getPosition() : "Unplaced";
                if (!stone.isPlacedOnBoard()) unplacedCount++;
                System.out.printf(" - %s (%s)%n", stone.getName(), status);
            }
            System.out.println("Total Unplaced: " + unplacedCount);
        }
        System.out.println("--------------------------");
    }

}