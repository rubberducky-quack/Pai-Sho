package game.engine.game_loop;

import game.board.GameBoard;
import game.engine.ui.ConsoleFrontEnd;
import game.engine.ui.FrontendInterface;
import game.engine.game_loop.turns.MovementController;
import game.player.PlayerCenk;
import game.pieces.AbstractStone;
import game.board.Position;
import game.ruleset.harmony_check.HarmonyChecker;
import game.ruleset.harmony_check.WinCheck;
import game.persistence.GameState;
import game.engine.ui.SpectatorView;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class GameLoopController {
    private final PlayerCenk player1;
    private final PlayerCenk player2;
    private PlayerCenk currentPlayer;
    private final GameBoard gameBoard;
    private final int harmonyWinGoal;
    private boolean gameRunning;
    private int turnCounter;
    private final FrontendInterface frontend;
    private final MovementController movementController;
    private final GameMode gameMode;
    private final GameState gameState;


    public GameLoopController() {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        this.gameMode = getGameModeInternal(scanner);
        this.movementController = new MovementController();

        // Setup players
        System.out.println("==============================");
        System.out.println("    Pai Sho Game Setup");
        System.out.println("==============================");
        this.player1 = setupPlayerInternal(scanner, 1, null, this.gameMode);
        this.player2 = setupPlayerInternal(scanner, 2, player1.getColor(), this.gameMode);

        // Setup game rules
        this.harmonyWinGoal = getHarmonyGoalInternal(scanner);

        // Create game objects - ALL IN BACKEND
        this.gameBoard = new GameBoard();

        // Initialize board shape - BACKEND RESPONSIBILITY
        initializeBoardShape();

        // Create frontend with NO board reference
        this.frontend = new ConsoleFrontEnd(this.player1, this.player2);

        // Initialize game state
        this.currentPlayer = player1;
        this.gameRunning = false;
        this.turnCounter = 0;

        this.gameState = new GameState(this.gameBoard, List.of(player1, player2), 0);
        // SpectatorView is registered just once in Main, not here.

        System.out.println("\nSetup Complete. Starting Game...");
    }

    private GameMode getGameModeInternal(Scanner scanner) {
        System.out.println("\n--- SELECT GAME MODE ---");
        System.out.println("1) NORMAL (only standard stones; win by line-of-five or "
                + "harmonies).");
        System.out.println("2) SPECIAL_STONES (7 standard stones + 3 random special stones per player).");
        System.out.println("3) BLITZ (standard stones only; max 15 turns; highest score wins).");
        while (true) {
            System.out.print("Enter 1 (NORMAL), 2 (SPECIAL_STONES), or 3 (BLITZ) for your mode: ");
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1" -> {
                    System.out.println("You chose NORMAL mode.\n");
                    return GameMode.NORMAL;
                }
                case "2" -> {
                    System.out.println("You chose SPECIAL_STONES mode.\n");
                    return GameMode.RANDOM_MODE;
                }
                case "3" -> {
                    System.out.println("You chose BLITZ mode.\n");
                    return GameMode.BLITZ;
                }
                default -> System.out.println("Invalid selection. Please enter 1, 2, or 3.");
            }
        }
    }

    // --- Backend Callback Implementation ---

    public boolean executePlace(PlayerCenk player, int stoneIndex, Position position) {
        List<AbstractStone> unplaced = player.getStones().stream()
                .filter(s -> !s.isPlacedOnBoard())
                .toList();
        if (stoneIndex < 0 || stoneIndex >= unplaced.size()) {
            frontend.displayMessage("Invalid stone index. Placement failed.");
            return false;
        }

        AbstractStone stoneToPlace = unplaced.get(stoneIndex);
        boolean success = player.placeStoneOnBoard(stoneToPlace, position, gameBoard, gameState);
        if (success) {
            gameState.setLastPlacedPosition(position);
            gameState.setLastMovedFrom(null);
            gameState.setLastMovedTo(null);
            return true;
        } else {
            frontend.displayMessage("Cannot place stone at " + position + ". Try again.");
            return false;
        }
    }

    public boolean executeMove(PlayerCenk player, Position start, Position end) {
        boolean success = player.moveStoneWithController(start, end, gameBoard, movementController, gameState);
        if (success) {
            gameState.setLastMovedFrom(start);
            gameState.setLastMovedTo(end);
            //gameState.setLastPlacedPosition(null);
        } else {
            frontend.displayMessage("Move failed. Please try again.");
        }
        return success;
    }

    // --- Board Initialization (BACKEND ONLY) ---
    private void initializeBoardShape() {
        System.out.println(">>> Initializing board shape...");
        int radiusSquared = (2 * 3 * 13) + 1; // = 79

        for (int x = 0; x < gameBoard.getWidth(); x++) {
            for (int y = 0; y < gameBoard.getHeight(); y++) {
                int logicalX = x - GameBoard.CENTER_OFFSET;
                int logicalY = y - GameBoard.CENTER_OFFSET;
                if (logicalX * logicalX + logicalY * logicalY > radiusSquared) {
                    gameBoard.getTile(x, y).setPlayable(false);
                }
            }
        }

        System.out.println(">>> Board shape initialized with circular boundary (radius² = " + radiusSquared + ")");
    }

    // --- Game Loop ---

    public void startGame() {
        if (gameRunning) {
            frontend.displayMessage("Warning: Game already running.");
            return;
        }

        frontend.displayMessage("Game starts now! Win by Line of 5 or " + harmonyWinGoal + " Harmonies.");
        gameRunning = true;
        turnCounter = 1;

        updateHarmonyCounts();

        // Main turn loop
        while (gameRunning) {
            // ----- Display phase -----
            frontend.displayBoard(this.gameBoard);
            frontend.displayScore();
            frontend.displayCurrentPlayerInfo(currentPlayer);
            frontend.displayMessage("Turn " + turnCounter + ": " + currentPlayer.getPlayername() + "'s move.");

            // ----- Action phase -----
            FrontendInterface.PlayerActionRequest actionRequest =
                    frontend.requestPlayerAction(currentPlayer);

            boolean turnCompleted;
            switch (actionRequest.getActionType()) {
                case PLACE -> turnCompleted = executePlace(currentPlayer,
                        actionRequest.getStoneIndex(),
                        actionRequest.getEndPosition());
                case MOVE  -> turnCompleted = executeMove(currentPlayer,
                        actionRequest.getStartPosition(),
                        actionRequest.getEndPosition());
                case QUIT  -> {
                    frontend.displayMessage(currentPlayer.getPlayername() + " quit the game.");
                    gameRunning = false;
                    continue;
                }
                case STONES -> {
                    frontend.displayMessage("Stones already displayed.");
                    continue;
                }
                default -> {
                    // Shouldn't happen
                    continue;
                }
            }

            // If action failed, re-prompt same player
            if (!turnCompleted) {
                continue;
            }

            // ----- Post-action: update state & check wins -----
            updateHarmonyCounts();

            //boolean lineWin = WinCheck.checkLineWin(gameBoard, currentPlayer);
            boolean lineWin = HarmonyChecker.checkHarmonyCircle(gameBoard, currentPlayer);
            boolean harmonyWin = currentPlayer.getHarmonyCount() >= harmonyWinGoal;
            String  winMessage = null;

            if (lineWin) {
                winMessage = currentPlayer.getPlayername() + " wins by forming a line!";
            } else if (harmonyWin) {
                winMessage = currentPlayer.getPlayername() + " wins with "
                        + currentPlayer.getHarmonyCount()
                        + " harmonies (Goal: " + harmonyWinGoal + ")!";
            }

            if (winMessage != null) {
                // Final board & game-over
                frontend.displayBoard(this.gameBoard);
                frontend.displayGameOver(winMessage);
                gameRunning = false;
                break;
            }

            // BLITZ mode or max-turns check
            if (this.gameMode == GameMode.BLITZ && turnCounter >= 15) {
                frontend.displayBoard(this.gameBoard);
                frontend.displayGameOver(getBlitzResult());
                gameRunning = false;
                break;
            } else if (this.gameMode != GameMode.BLITZ && turnCounter >= 100) {
                frontend.displayBoard(this.gameBoard);
                frontend.displayGameOver("It's a tie! Max turns (100) reached.");
                gameRunning = false;
                break;
            }

            // ----- Only once per completed turn: update spectators -----
            gameState.notifyObservers();
            //frontend.displayBoard(this.gameBoard);

            // ----- Advance turn and counter -----
            advanceTurn();
            turnCounter++;
        }

        frontend.displayMessage("Game sequence finished.");
    }

    private String getBlitzResult() {
        int p1H = player1.getHarmonyCount();
        int p2H = player2.getHarmonyCount();
        if (p1H > p2H) {
            return player1.getPlayername() + " wins with " + p1H + " harmonies!";
        } else if (p1H < p2H) {
            return player2.getPlayername() + " wins with " + p2H + " harmonies!";
        } else {
            return "BLITZ ends in a tie: both had " + p1H + " harmonies.";
        }
    }

    // --- Helper methods ---

    private void advanceTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        gameState.setCurrentPlayerIndex((currentPlayer == player1) ? 0 : 1);
    }

    private void updateHarmonyCounts() {
        int p1H = HarmonyChecker.calculateCurrentSimpleHarmonies(gameBoard, player1);
        player1.setHarmonyCount(p1H);
        int p2H = HarmonyChecker.calculateCurrentSimpleHarmonies(gameBoard, player2);
        player2.setHarmonyCount(p2H);
    }

    private PlayerCenk setupPlayerInternal(Scanner scanner,
                                           int playerNumber,
                                           String otherPlayerColor,
                                           GameMode gameMode) {
        String name;
        String color;
        boolean colorOk = false;

        System.out.println("\n--- Player " + playerNumber + " Setup ---");

        // Name prompt
        do {
            System.out.print("Enter name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
            }
        } while (name.isEmpty());

        // Color prompt
        do {
            System.out.print("Enter color: ");
            color = scanner.nextLine().trim();
            if (color.isEmpty()) {
                System.out.println("Color cannot be empty.");
            } else if (color.equalsIgnoreCase(otherPlayerColor)) {
                System.out.println("Color must differ from Player " + (3 - playerNumber) + ".");
            } else {
                colorOk = true;
            }
        } while (!colorOk);

        System.out.println("Player " + playerNumber + ": " + name + " (" + color + ")");
        return new PlayerCenk(name, color, gameMode);
    }

    private int getHarmonyGoalInternal(Scanner scanner) {
        int goal = 0;
        System.out.println("\n--- Game Rules ---");
        while (goal <= 0) {
            System.out.print("Harmonies to win? (e.g., 5): ");
            try {
                goal = Integer.parseInt(scanner.nextLine().trim());
                if (goal <= 0) {
                    System.out.println("Positive number required.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
        System.out.println("Harmony goal: " + goal);
        return goal;
    }

    public GameState getGameState() {
        return this.gameState;
    }
}
