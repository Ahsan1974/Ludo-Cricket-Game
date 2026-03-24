package org.example.ludocricket.model.enums;

/**
 * GamePhase
 *
 * Represents the current phase of a Ludo Cricket match.
 * Useful for managing UI state transitions and enforcing rules.
 */
public enum GamePhase {
    NOT_STARTED,   // Waiting for player count / start game
    IN_PROGRESS,   // Game running
    PAUSED,        // Game temporarily stopped
    COMPLETED;     // Game finished

    /**
     * Returns a readable name for display in UI.
     */
    public String getDisplayName() {
        return switch (this) {
            case NOT_STARTED -> "Not Started";
            case IN_PROGRESS -> "In Progress";
            case PAUSED -> "Paused";
            case COMPLETED -> "Completed";
        };
    }
}
