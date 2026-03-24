//package org.example.ludocricket.view;
//
//import com.vaadin.flow.component.UI;
//import com.vaadin.flow.component.button.Button;
//import com.vaadin.flow.component.html.H1;
//import com.vaadin.flow.component.html.Paragraph;
//import com.vaadin.flow.component.notification.Notification;
//import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
//import com.vaadin.flow.component.orderedlayout.VerticalLayout;
//import com.vaadin.flow.router.*;
//import jakarta.annotation.security.PermitAll;
//import org.example.ludocricket.model.GameState;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.example.ludocricket.service.GameService;
//
///**
// * BoardView
// *
// * Main game screen for the Ludo Cricket game.
// * Displays the board, dice, and player info.
// * For now, this version supports local play on a single device.
// */
//@PageTitle("Ludo Cricket - Game Board")
//@Route("board")
//@PermitAll
//public class BoardView extends VerticalLayout implements BeforeEnterObserver {
//
//    private final GameService gameService;
//
//    private int playerCount;
//    private GameState gameState;
//
//    private final H1 header = new H1("🏏 Ludo Cricket Match");
//    private final Paragraph playerInfo = new Paragraph();
//    private final Paragraph diceResult = new Paragraph();
//    private final Button rollDiceButton = new Button("🎲 Roll Dice");
//    private final Button backButton = new Button("← Back to Menu", e -> UI.getCurrent().navigate(""));
//
//    @Autowired
//    public BoardView(GameService gameService) {
//        this.gameService = gameService;
//
//        setSizeFull();
//        setPadding(true);
//        setSpacing(true);
//        setAlignItems(Alignment.CENTER);
//
//        header.getStyle().set("color", "#007bff");
//        playerInfo.getStyle().set("font-weight", "bold");
//        diceResult.getStyle().set("font-size", "1.2em");
//
//        // Configure dice button
//        rollDiceButton.getStyle().set("background-color", "#007bff");
//        rollDiceButton.getStyle().set("color", "white");
//        rollDiceButton.getStyle().set("font-weight", "bold");
//        rollDiceButton.addClickListener(e -> rollDice());
//
//        // Layout
//        HorizontalLayout controls = new HorizontalLayout(rollDiceButton, backButton);
//        controls.setSpacing(true);
//
//        add(header, playerInfo, diceResult, controls);
//    }
//
//    /**
//     * Reads the 'players' query parameter from MainView and initializes the game.
//     */
//    @Override
//    public void beforeEnter(BeforeEnterEvent event) {
//        Location location = event.getLocation();
//        QueryParameters queryParams = location.getQueryParameters();
//
//        String playersParam = queryParams.getParameters()
//                .getOrDefault("players", java.util.List.of("2"))
//                .get(0);
//
//        try {
//            playerCount = Integer.parseInt(playersParam);
//        } catch (NumberFormatException e) {
//            playerCount = 2;
//        }
//
//        // Initialize game state
//        gameState = gameService.newGame(playerCount);
//
//        playerInfo.setText("Players: " + playerCount + " | Current Turn: Player " + gameState.getCurrentPlayerIndex());
//        diceResult.setText("Roll the dice to start!");
//    }
//
//    /**
//     * Simulates dice rolling and updates the display.
//     */
//    private void rollDice() {
//        int value = gameService.rollDice(gameState);
//        diceResult.setText("🎲 Dice rolled: " + value);
//
//        // Update which player's turn it is
//        playerInfo.setText("Current Turn: Player " + gameState.getCurrentPlayerIndex());
//
//        Notification.show("Player " + gameState.getCurrentPlayerIndex() + " rolled a " + value, 2000, Notification.Position.MIDDLE);
//    }
//}

package org.example.ludocricket.view;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.example.ludocricket.model.DiceResult;
import org.example.ludocricket.model.GameState;
import org.example.ludocricket.model.Player;
import org.example.ludocricket.service.GameService;
import org.example.ludocricket.view.components.BoardComponent;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * BoardView
 * --------------------------------------
 * Main game screen for Ludo Cricket.
 * Integrates directly with GameService to manage turns, dice rolls, and game updates.
 */
@Route("board")
@PageTitle("Ludo Cricket Board")
public class BoardView extends VerticalLayout {

    private final GameService gameService;
    private final BoardComponent boardComponent;

    private final H1 title = new H1("🏏 Ludo Cricket Match");
    private final Paragraph status = new Paragraph();
    private final Image diceImage = new Image("images/dice1.png", "Dice");
    private final Paragraph resultLabel = new Paragraph("Roll the dice to start!");

    private final Button rollButton = new Button("🎲 Roll Dice");
    private final Button backButton = new Button("← Back to Menu");

    @Autowired
    public BoardView(GameService gameService) {
        this.gameService = gameService;

        //  Auto-start a default game if none is initialized
        if (!gameService.isGameInitialized()) {
            gameService.newGame(2); // Default 2-player setup
            Notification.show("Starting default 2-player game...", 3000, Notification.Position.TOP_CENTER);
        }

        this.boardComponent = new BoardComponent(gameService);

        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        setSizeFull();
        getStyle().set("background-color", "#f8f9fa");

        diceImage.setWidth("90px");
        diceImage.setHeight("90px");

        rollButton.getStyle().set("background-color", "#007bff");
        rollButton.getStyle().set("color", "white");
        rollButton.getStyle().set("font-weight", "bold");
        rollButton.getStyle().set("border-radius", "8px");

        backButton.getStyle().set("margin-top", "10px");
        backButton.getStyle().set("background-color", "#e9ecef");
        backButton.getStyle().set("color", "#007bff");
        backButton.getStyle().set("font-weight", "500");
        backButton.getStyle().set("border-radius", "8px");

        rollButton.addClickListener(e -> rollDice());
        backButton.addClickListener(e -> UI.getCurrent().navigate(""));

        updateStatus();

        //  Add all UI components to layout
        add(
                title,
                status,
                boardComponent,
                diceImage,
                resultLabel,
                rollButton,
                backButton
        );
    }

    /**
     * Handles dice rolling logic.
     */
    private void rollDice() {
        GameState state = gameService.getGameState();
        if (state == null || state.getPlayers().isEmpty()) {
            resultLabel.setText("⚠ Game not initialized! Go back and start a new game.");
            return;
        }

        DiceResult diceResult = gameService.rollDice();
        int value = diceResult.getValue();

        // Update dice image
        diceImage.setSrc("images/dice" + value + ".png");

        resultLabel.setText(diceResult.getPlayerName() + " rolled a " + value + "!");

        // Update player runs (simulate cricket scoring)
        Player currentPlayer = state.getPlayers().get(state.getCurrentPlayerIndex());
        currentPlayer.addRuns(value);

        // Move the player's token on the board
        boardComponent.moveToken(currentPlayer, value);

        // Next player's turn
        gameService.nextTurn();

        updateStatus();
    }

    /**
     * Refreshes the header showing current player and total players.
     */
    private void updateStatus() {
        GameState state = gameService.getGameState();

        if (state == null || state.getPlayers().isEmpty()) {
            status.setText("Waiting for game initialization...");
            return;
        }

        Player currentPlayer = state.getPlayers().get(state.getCurrentPlayerIndex());
        status.setText("Players: " + state.getTotalPlayers() +
                " | Current Turn: " + currentPlayer.getName() +
                " | Runs: " + currentPlayer.getRuns());
    }
}
