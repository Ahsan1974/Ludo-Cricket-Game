package org.example.ludocricket.model;

import java.io.Serializable;

/**
 * Token
 *
 * Represents a movable piece on the Ludo board.
 * Each player typically has 4 tokens, starting at position 0.
 * In later versions, you can assign x/y coordinates or board cell IDs.
 */
public class Token implements Serializable {

    private int id;
    private int playerId;
    private int position; // current board index or step
    private boolean isHome;     // true if token not yet entered the board
    private boolean isFinished; // true if token reached the goal

    public Token() {
    }

    public Token(int id, int playerId, int position) {
        this.id = id;
        this.playerId = playerId;
        this.position = position;
        this.isHome = true;
        this.isFinished = false;
    }

    public int getId() {
        return id;
    }

    public int getPlayerId() {
        return playerId;
    }

    public int getPosition() {
        return position;
    }

    public boolean isHome() {
        return isHome;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setHome(boolean home) {
        isHome = home;
    }

    public void setFinished(boolean finished) {
        isFinished = finished;
    }

    @Override
    public String toString() {
        return "Token{" +
                "id=" + id +
                ", playerId=" + playerId +
                ", position=" + position +
                ", isHome=" + isHome +
                ", isFinished=" + isFinished +
                '}';
    }
}
