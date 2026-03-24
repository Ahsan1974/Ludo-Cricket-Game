package org.example.ludocricket.model.enums;

/**
 * TokenColor
 *
 * Enum representing the color assigned to each player's tokens.
 * Used for UI coloring and player identification.
 */
public enum TokenColor {
    RED("#ff4757"),
    GREEN("#2ed573"),
    BLUE("#1e90ff"),
    ORANGE("#ffa502"),
    YELLOW("#f1c40f"),
    PURPLE("#9b59b6");

    private final String hexCode;

    TokenColor(String hexCode) {
        this.hexCode = hexCode;
    }

    public String getHexCode() {
        return hexCode;
    }

    /**
     * Returns a TokenColor based on player index (1–4 range).
     */
    public static TokenColor fromPlayerIndex(int index) {
        return switch (index) {
            case 1 -> RED;
            case 2 -> GREEN;
            case 3 -> BLUE;
            case 4 -> ORANGE;
            default -> YELLOW;
        };
    }
}
