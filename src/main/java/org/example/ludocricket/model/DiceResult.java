package org.example.ludocricket.model;

import java.io.Serializable;

/**
 * DiceResult
 *
 * Represents the result of a dice roll event.
 * Contains the rolled value and the player who rolled it.
 * Can be expanded later for animation or multiplayer synchronization.
 */
public class DiceResult implements Serializable {

    private int playerId;
    private int value;
    private String playerName;

    public DiceResult() {
    }

    public DiceResult(int playerId, String playerName, int value) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.value = value;
    }

    public DiceResult(String name, int value) {
        this.playerName=name;
        this.value = value;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    @Override
    public String toString() {
        return "DiceResult{" +
                "playerId=" + playerId +
                ", playerName='" + playerName + '\'' +
                ", value=" + value +
                '}';
    }
}
