package org.example.ludocricket.service;

import org.example.ludocricket.model.DiceResult;
import org.example.ludocricket.model.GameState;
import org.example.ludocricket.model.Player;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * GameService
 * --------------------------------------
 * Manages the game logic for Ludo Cricket.
 * Stores current game state in memory and handles
 * dice rolls, scoring, and turn management.
 */
@Service
public class GameService {

    private final Random random = new Random();
    private GameState currentGameState; // ✅ store active game in memory

    /**
     * Creates a new game with the given number of players.
     *
     * @param playerCount number of players (2–4)
     * @return initialized GameState
     */
    public GameState newGame(int playerCount) {
        if (playerCount < 2 || playerCount > 4) {
            throw new IllegalArgumentException("Player count must be between 2 and 4");
        }

        List<Player> players = new ArrayList<>();

        for (int i = 1; i <= playerCount; i++) {
            Player player = new Player(i, "Player " + i, getPlayerColor(i));
            players.add(player);
        }

        currentGameState = new GameState();
        currentGameState.setPlayers(players);
        currentGameState.setCurrentPlayerIndex(0);
        currentGameState.setTotalPlayers(playerCount);
        currentGameState.setDiceLastValue(0);

        return currentGameState;
    }

    /**
     * Rolls a dice (1–6) and updates the game state.
     *
     * @return DiceResult (value + player info)
     */
    public DiceResult rollDice() {
        ensureGameInitialized();

        int value = random.nextInt(6) + 1;
        currentGameState.setDiceLastValue(value);

        Player currentPlayer = getCurrentPlayer();
        currentPlayer.addRuns(value);

        return new DiceResult(currentPlayer.getName(), value);
    }

    public boolean isGameInitialized() {
        return this.currentGameState != null;
    }


    /**
     * Moves the game turn to the next player.
     */
    public void nextTurn() {
        ensureGameInitialized();

        int nextIndex = (currentGameState.getCurrentPlayerIndex() + 1)
                % currentGameState.getTotalPlayers();
        currentGameState.setCurrentPlayerIndex(nextIndex);
    }

    /**
     * Gets the currently active player.
     */
    public Player getCurrentPlayer() {
        ensureGameInitialized();
        return currentGameState.getPlayers().get(currentGameState.getCurrentPlayerIndex());
    }

    /**
     * Returns the current game state (used by BoardView).
     */
    public GameState getGameState() {
        ensureGameInitialized();
        return currentGameState;
    }

    /**
     * Simple player color assignment.
     */
    private String getPlayerColor(int playerNumber) {
        return switch (playerNumber) {
            case 1 -> "red";
            case 2 -> "green";
            case 3 -> "blue";
            case 4 -> "orange";
            default -> "gray";
        };
    }

    /**
     * Ensures that a game has been initialized before accessing it.
     */
    private void ensureGameInitialized() {
        if (currentGameState == null) {
            throw new IllegalStateException("Game has not been initialized. Please start a new game.");
        }
    }
}
