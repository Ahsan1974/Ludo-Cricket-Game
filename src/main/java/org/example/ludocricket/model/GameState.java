package org.example.ludocricket.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * GameState
 *
 * Represents the entire in-memory state of the current Ludo Cricket match.
 * Holds information about players, current turn, dice value, and overall progress.
 */
public class GameState implements Serializable {

    private List<Player> players = new ArrayList<>();
    private int totalPlayers;
    private int currentPlayerIndex;
    private int diceLastValue;

    public GameState() {
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public int getTotalPlayers() {
        return totalPlayers;
    }

    public void setTotalPlayers(int totalPlayers) {
        this.totalPlayers = totalPlayers;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public void setCurrentPlayerIndex(int currentPlayerIndex) {
        this.currentPlayerIndex = currentPlayerIndex;
    }

    public int getDiceLastValue() {
        return diceLastValue;
    }

    public void setDiceLastValue(int diceLastValue) {
        this.diceLastValue = diceLastValue;
    }

    /**
     * Finds a player by ID.
     */
    public Player getPlayerById(int id) {
        return players.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public String toString() {
        return "GameState{" +
                "players=" + players +
                ", totalPlayers=" + totalPlayers +
                ", currentPlayerIndex=" + currentPlayerIndex +
                ", diceLastValue=" + diceLastValue +
                '}';
    }
}
