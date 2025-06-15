package test.java;

import game.board.GameBoard;
import game.board.Position;
import game.persistence.GameSaverLoader;
import game.persistence.GameState;
import game.player.PlayerCenk;
import game.pieces.AbstractStone;
import game.pieces.StandardStone;
import game.engine.ui.SpectatorView;


import java.util.List;

public class GameStateTest {

    public static void main(String[] args) {
        // 1. Erstelle Spielbrett und Spieler
        GameBoard board = new GameBoard();
        PlayerCenk player = new PlayerCenk();

        // 2. Lege einen Stein aufs Brett
        AbstractStone stone = player.getFirstUnplacedStone();
        if (stone == null) {
            // If player has no stones, create one manually with proper owner
            stone = new StandardStone(player, "test-stone", "blue");
            // Add the stone to player's collection if needed
        }


        boolean placementSuccessful = board.placeStone(new Position(5, 5), stone);
        if (!placementSuccessful) {
            System.err.println("❌ Failed to place stone on the board");
            return;
        }


        // 3. Erstelle GameState
        GameState gameState = new GameState();
        gameState.setPlayers(List.of(player));
        gameState.setBoard(board);
        gameState.registerObserver(new SpectatorView());

        //3.1 ✅ Beobachter hinzfügen (SpectatorView registrieren)
        gameState.registerObserver(new SpectatorView());

        // 4. Speicher als JSON
        String filename = "gameState.json";
        try {
            GameSaverLoader.saveAsJson(gameState, filename);
            System.out.println("✅ Spielstand gespeichert als " + filename);
        } catch (Exception e) {
            System.err.println("❌ Fehler beim Speichern:");
            e.printStackTrace();
        }

        // 5. Lade das Spiel zurück
        try {
            GameState loaded = GameSaverLoader.loadFromJson(filename);
            restoreStoneOwnership(loaded);  // 🔧 Wichtig: Besitzer-Beziehung wiederherstellen
            System.out.println("✅ Spielstand erfolgreich geladen!");
            System.out.println(loaded); // optional: toString() in GameState implementieren
        } catch (Exception e) {
            System.err.println("❌ Fehler beim Laden:");
            e.printStackTrace();
        }
    }

     /* Re-establishes ownership of stones after deserialization.
     * This is needed because Jackson can't always reconstruct circular references.


      */
    private static void restoreStoneOwnership(GameState state) {
        for (PlayerCenk player : state.getPlayers()) {
            for (AbstractStone stone : player.getStones()) {
                stone.setOwner(player);
            }
        }
    }

}
