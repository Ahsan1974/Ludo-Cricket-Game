package org.example.ludocricket.view.components;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.notification.Notification;

import java.util.Random;

/**
 * DiceComponent
 *
 * Represents a dice that can be rolled by the user.
 * For now, the dice roll is local (random 1–6) and emits an event visually.
 */
public class DiceComponent extends Div {

    private final Image diceImage;
    private final Button rollButton;
    private final Random random = new Random();
    private int lastRoll = 1;

    public DiceComponent() {
        setWidth("150px");
        setHeight("150px");
//        setAlignSelf(Alignment.CENTER);
        getStyle().set("text-align", "center");

        diceImage = new Image("images/dice1.png", "Dice");
        diceImage.setWidth("100px");
        diceImage.setHeight("100px");

        rollButton = new Button("Roll 🎲", event -> rollDice());
        rollButton.getStyle().set("margin-top", "10px");
        rollButton.getStyle().set("background-color", "#007bff");
        rollButton.getStyle().set("color", "white");
        rollButton.getStyle().set("font-weight", "bold");

        add(diceImage, rollButton);
    }

    private void rollDice() {
        lastRoll = random.nextInt(6) + 1;
        diceImage.setSrc("images/dice" + lastRoll + ".png");
        Notification.show("You rolled a " + lastRoll, 1500, Notification.Position.MIDDLE);
    }

    public int getLastRoll() {
        return lastRoll;
    }
}
