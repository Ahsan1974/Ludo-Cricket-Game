package org.example.ludocricket.view.components;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

/**
 * PlayerPanel
 *
 * Displays one player's info (name, runs, wickets).
 * Can be visually updated to highlight the active player's turn.
 */
public class PlayerPanel extends HorizontalLayout {

    private final Span nameLabel;
    private final Span runsLabel;
    private final Span wicketsLabel;

    private boolean active;

    public PlayerPanel(String playerName, String colorHex) {
        setSpacing(true);
        setPadding(true);
        getStyle().set("border", "2px solid " + colorHex);
        getStyle().set("border-radius", "10px");
        getStyle().set("padding", "10px");
        getStyle().set("width", "300px");
        getStyle().set("background-color", "#ffffff");

        nameLabel = new Span("👤 " + playerName);
        nameLabel.getStyle().set("font-weight", "bold");

        runsLabel = new Span("🏃 Runs: 0");
        wicketsLabel = new Span("🎯 Wickets: 0");

        add(nameLabel, runsLabel, wicketsLabel);
    }

    public void setRuns(int runs) {
        runsLabel.setText("🏃 Runs: " + runs);
    }

    public void setWickets(int wickets) {
        wicketsLabel.setText("🎯 Wickets: " + wickets);
    }

    public void setActive(boolean isActive) {
        this.active = isActive;
        if (isActive) {
            getStyle().set("background-color", "#e8f0fe");
        } else {
            getStyle().set("background-color", "#ffffff");
        }
    }

    public boolean isActive() {
        return active;
    }
}
