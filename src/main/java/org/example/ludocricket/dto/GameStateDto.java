package org.example.ludocricket.dto;

import org.example.ludocricket.model.Player;

import java.io.Serializable;
import java.util.List;

/**
 * GameStateDto
 *
 * Lightweight data transfer object used to expose
 * game information to the UI or API without exposing
 * full internal GameState structure.
 *
 * This is useful if you later build REST endpoints
 * or Vaadin service bindings that don’t require
 * internal logic properties.
 */
public class GameStateDto implements Serializable {

    private int currentPlayerId;
    private String currentPlayerName;
    private int diceLastValue;
    private int totalPlayers;
    private List<Player> players;

    public GameStateDto() {}

    public GameStateDto(int currentPlayerId, String currentPlayerName,
                        int diceLastValue, int totalPlayers, List<Player> players) {
        this.currentPlayerId = currentPlayerId;
        this.currentPlayerName = currentPlayerName;
        this.diceLastValue = diceLastValue;
        this.totalPlayers = totalPlayers;
        this.players = players;
    }

    public int getCurrentPlayerId() {
        return currentPlayerId;
    }

    public void setCurrentPlayerId(int currentPlayerId) {
        this.currentPlayerId = currentPlayerId;
    }

    public String getCurrentPlayerName() {
        return currentPlayerName;
    }

    public void setCurrentPlayerName(String currentPlayerName) {
        this.currentPlayerName = currentPlayerName;
    }

    public int getDiceLastValue() {
        return diceLastValue;
    }

    public void setDiceLastValue(int diceLastValue) {
        this.diceLastValue = diceLastValue;
    }

    public int getTotalPlayers() {
        return totalPlayers;
    }

    public void setTotalPlayers(int totalPlayers) {
        this.totalPlayers = totalPlayers;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    @Override
    public String toString() {
        return "GameStateDto{" +
                "currentPlayerId=" + currentPlayerId +
                ", currentPlayerName='" + currentPlayerName + '\'' +
                ", diceLastValue=" + diceLastValue +
                ", totalPlayers=" + totalPlayers +
                ", players=" + players +
                '}';
    }
}
