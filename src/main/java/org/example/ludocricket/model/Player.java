package org.example.ludocricket.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Player
 *
 * Represents a single player in the Ludo Cricket game.
 * Tracks basic stats like runs, wickets, color, and owned tokens.
 */
public class Player implements Serializable {

    private int id;
    private String name;
    private String color;
    private int runs;
    private int wickets;
    private List<Token> tokens = new ArrayList<>();

    public Player() {
    }

    public Player(int id, String name, String color) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.runs = 0;
        this.wickets = 0;

        // Create 4 tokens for each player by default
        for (int i = 1; i <= 4; i++) {
            tokens.add(new Token(i, this.id, 0));
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getRuns() {
        return runs;
    }

    public int getWickets() {
        return wickets;
    }

    public List<Token> getTokens() {
        return tokens;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public void setWickets(int wickets) {
        this.wickets = wickets;
    }

    public void setTokens(List<Token> tokens) {
        this.tokens = tokens;
    }

    public void addRuns(int value) {
        this.runs += value;
    }

    public void addWicket() {
        this.wickets += 1;
    }

    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", runs=" + runs +
                ", wickets=" + wickets +
                '}';
    }
}
