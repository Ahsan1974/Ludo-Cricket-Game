package org.example.ludocricket.view;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.PageTitle;
import jakarta.annotation.security.PermitAll;

/**
 * MainView
 *
 * Landing screen for the Ludo Cricket game.
 * Allows the user to choose number of players (2, 3, or 4)
 * and start the game (navigates to BoardView).
 */
@PageTitle("Ludo Cricket - Main Menu")
@Route("") // root route
@PermitAll
public class MainView extends VerticalLayout {

    private final ComboBox<Integer> playerSelector;
    private final Button startButton;

    public MainView() {
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        setSpacing(true);
        setPadding(true);

        // Heading
        H1 title = new H1("🏏 Ludo Cricket");
        title.getStyle().set("color", "#007bff");

        // Subtitle
        Paragraph subtitle = new Paragraph("Select number of players and start your match!");
        subtitle.getStyle().set("marginBottom", "20px");

        // Player selection
        playerSelector = new ComboBox<>("Number of Players");
        playerSelector.setItems(2, 3, 4);
        playerSelector.setPlaceholder("Choose players...");
        playerSelector.setWidth("250px");

        // Start button
        startButton = new Button("Start Game", event -> startGame());
        startButton.setEnabled(false);
        startButton.getStyle().set("background-color", "#007bff");
        startButton.getStyle().set("color", "white");
        startButton.getStyle().set("font-weight", "bold");

        // Enable start button when a selection is made
        playerSelector.addValueChangeListener(e -> startButton.setEnabled(e.getValue() != null));

        // Layout
        add(title, subtitle, playerSelector, startButton);
    }

    /**
     * Navigate to the BoardView and pass the selected player count as a query parameter.
     */
    private void startGame() {
        Integer players = playerSelector.getValue();
        if (players != null) {
            // Navigate to BoardView with player count as query parameter
            UI.getCurrent().navigate("board?players=" + players);
        }
    }
}
