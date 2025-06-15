package game.engine.ui;

import game.board.Position;
import game.persistence.GameObserver;
import game.persistence.GameState;

public class SpectatorView implements GameObserver {

    @Override
    public void onGameStateChanged(GameState state) {
        String currentPlayer = state.getPlayers().get(state.getCurrentPlayerIndex()).getPlayername();
        Position lastPlaced = state.getLastPlacedPosition();
        Position movedFrom = state.getLastMovedFrom();
        Position movedTo = state.getLastMovedTo();

        System.out.println();
        System.out.println("╭────────────────────────────────────────────╮");
        System.out.println("│ 🔭 Spectator View – Game State Update      │");
        System.out.println("├────────────────────────────────────────────┤");

        System.out.println(state.getBoard()); // Board-Ausgabe

        System.out.println("├────────────────────────────────────────────┤");

        printRow("👤 Current Player:", currentPlayer);

        if (lastPlaced != null) {
            printRow("📍 Last placed at:", lastPlaced.toString());
        }

        if (movedFrom != null && movedTo != null) {
            printRow("↔️ Last move:", movedFrom + " ➝ " + movedTo);
        }

        System.out.println("╰────────────────────────────────────────────╯");
        System.out.println();
    }

    /**
     * Druckt eine Zeile mit Ausrichtung und Rahmen.
     */
    private void printRow(String label, String content) {
        int totalWidth = 44;
        int labelWidth = 20;
        int contentWidth = totalWidth - labelWidth - 3; // │ + space + │

        String cleanLabel = String.format("%-" + labelWidth + "s", label);
        String cleanContent = String.format("%-" + contentWidth + "s", content);

        System.out.printf("│ %s%s│\n", cleanLabel, cleanContent);
    }
}
