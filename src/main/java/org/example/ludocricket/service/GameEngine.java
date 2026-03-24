package org.example.ludocricket.service;

import org.example.ludocricket.model.GameState;
import org.example.ludocricket.model.Player;
import org.springframework.stereotype.Component;
import org.example.ludocricket.model.Token;

import java.util.List;
import java.util.Random;

/**
 * GameEngine
 *
 * Core logic engine for Ludo Cricket.
 * Responsible for applying game rules, calculating scores,
 * and updating the GameState after dice rolls or token moves.
 */
@Component
public class GameEngine {

    private final Random random = new Random();

    /**
     * Rolls a dice and updates the game state accordingly.
     * Returns the dice result.
     */
    public int rollDice(GameState state) {
        int diceValue = random.nextInt(6) + 1;
        state.setDiceLastValue(diceValue);

        Player currentPlayer = getCurrentPlayer(state);

        // Simple logic: add runs equal to dice value
        currentPlayer.addRuns(diceValue);

        // Optional rule: if diceValue == 1, player loses a wicket (example rule)
        if (diceValue == 1) {
            currentPlayer.addWicket();
        }

        // Rotate turn
        rotateTurn(state);

        return diceValue;
    }

    /**
     * Moves a token on the board (placeholder logic for now).
     * In a future version, this will manage token coordinates and collisions.
     */
    public void moveToken(GameState state, Player player, Token token, int steps) {
        int newPos = token.getPosition() + steps;
        token.setPosition(newPos);

        // For demo: if position exceeds 50, reset and add a wicket
        if (newPos > 50) {
            token.setPosition(0);
            player.addWicket();
        }
    }

    /**
     * Rotates to the next player's turn.
     */
    private void rotateTurn(GameState state) {
        int next = state.getCurrentPlayerIndex() + 1;
        if (next > state.getTotalPlayers()) {
            next = 1;
        }
        state.setCurrentPlayerIndex(next);
    }

    /**
     * Returns the current active player.
     */
    private Player getCurrentPlayer(GameState state) {
        List<Player> players = state.getPlayers();
        return players.stream()
                .filter(p -> p.getId() == state.getCurrentPlayerIndex())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No active player found"));
    }

    /**
     * Resets the entire game state to start again.
     */
    public void resetGame(GameState state) {
        state.getPlayers().forEach(p -> {
            p.setRuns(0);
            p.setWickets(0);
            p.getTokens().forEach(t -> t.setPosition(0));
        });
        state.setDiceLastValue(0);
        state.setCurrentPlayerIndex(1);
    }
}
