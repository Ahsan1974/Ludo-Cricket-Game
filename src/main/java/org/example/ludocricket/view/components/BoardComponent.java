package org.example.ludocricket.view.components;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.example.ludocricket.model.GameState;
import org.example.ludocricket.model.Player;
import org.example.ludocricket.service.GameService;

import java.util.HashMap;
import java.util.Map;

/**
 * BoardComponent
 * ----------------------------------------
 * A modern 3x3 visual grid for Ludo Cricket using CSS Grid (Vaadin 24+ compatible).
 * Displays player tokens and updates after each dice roll.
 */
public class BoardComponent extends VerticalLayout {

    private final GameService gameService;
    private final Div gridContainer = new Div();
    private final Map<Player, Integer> playerPositions = new HashMap<>();

    private static final int GRID_SIZE = 3; // 3x3
    private static final int TOTAL_CELLS = GRID_SIZE * GRID_SIZE;

    public BoardComponent(GameService gameService) {
        this.gameService = gameService;

        setAlignItems(Alignment.CENTER);
        setPadding(true);
        getStyle().set("margin-top", "20px");

        // Set up grid container (CSS Grid)
        gridContainer.setWidth("320px");
        gridContainer.setHeight("320px");
        gridContainer.getStyle().set("display", "grid");
        gridContainer.getStyle().set("grid-template-columns", "repeat(3, 1fr)");
        gridContainer.getStyle().set("grid-template-rows", "repeat(3, 1fr)");
        gridContainer.getStyle().set("gap", "4px");
        gridContainer.getStyle().set("border", "2px solid #ccc");
        gridContainer.getStyle().set("border-radius", "10px");
        gridContainer.getStyle().set("background-color", "#ffffff");

        initializeBoard();
        add(gridContainer);
    }

    /**
     * Initializes the empty 3x3 board cells.
     */
    private void initializeBoard() {
        gridContainer.removeAll();

        for (int i = 0; i < TOTAL_CELLS; i++) {
            Div cell = new Div();
            cell.setWidth("100%");
            cell.setHeight("100%");
            cell.getStyle().set("border", "1px solid #ddd");
            cell.getStyle().set("display", "flex");
            cell.getStyle().set("align-items", "center");
            cell.getStyle().set("justify-content", "center");
            cell.getStyle().set("background-color", "#f8f9fa");
            cell.getStyle().set("border-radius", "6px");
            gridContainer.add(cell);
        }

        updateTokens();
    }

    /**
     * Moves the player's token after a dice roll.
     */
    public void moveToken(Player player, int steps) {
        int currentPos = playerPositions.getOrDefault(player, 0);
        int newPos = (currentPos + steps) % TOTAL_CELLS; // wrap around 9 cells
        playerPositions.put(player, newPos);
        updateTokens();
    }

    /**
     * Renders all tokens on the board.
     */
    public void updateTokens() {
        // Clear existing tokens
        gridContainer.getChildren().forEach(component -> {
            if (component instanceof Div cell) {
                cell.removeAll();
            }
        });

        GameState state = gameService.getGameState();
        if (state == null || state.getPlayers().isEmpty()) return;

        for (Player player : state.getPlayers()) {
            int pos = playerPositions.getOrDefault(player, 0);

            Image token = new Image("images/token-" + player.getColor() + ".png", "Player Token");
            token.setWidth("40px");
            token.setHeight("40px");
            token.getStyle().set("border-radius", "50%");
            token.getStyle().set("transition", "transform 0.2s ease-in-out");

            // Highlight current player's token
            Player current = state.getPlayers().get(state.getCurrentPlayerIndex());
            if (current.equals(player)) {
                token.getStyle().set("border", "3px solid #007bff");
                token.getStyle().set("box-shadow", "0 0 10px #007bff");
            }

            // Add token to the correct cell
            Div cell = (Div) gridContainer.getChildren().toArray()[pos];
            cell.add(token);
        }
    }
}
