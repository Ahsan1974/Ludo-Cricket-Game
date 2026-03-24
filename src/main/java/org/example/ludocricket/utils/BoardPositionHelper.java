package org.example.ludocricket.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * BoardPositionHelper
 *
 * Utility class for converting logical board positions
 * (0 → N) to visual coordinates or cell indices.
 *
 * This is useful for drawing tokens on the board grid
 * or animating moves in the Vaadin UI.
 *
 * For now, we simulate a 3x3 grid (9 cells) for simplicity,
 * but this can be expanded later to a full 15x15 or 17x17 Ludo grid.
 */
public class BoardPositionHelper {

    private static final int GRID_SIZE = 3;

    /**
     * Returns a coordinate mapping (row, col) for a given linear board index.
     * Example: position 0 → (0,0), position 4 → (1,1), etc.
     *
     * @param index board cell index (0–8 for 3x3 grid)
     * @return map with keys: "row" and "col"
     */
    public static Map<String, Integer> getCoordinates(int index) {
        Map<String, Integer> coords = new HashMap<>();
        int row = index / GRID_SIZE;
        int col = index % GRID_SIZE;
        coords.put("row", row);
        coords.put("col", col);
        return coords;
    }

    /**
     * Converts a (row, col) pair into a linear board index.
     *
     * @param row row index (0–GRID_SIZE-1)
     * @param col column index (0–GRID_SIZE-1)
     * @return integer cell index
     */
    public static int getIndex(int row, int col) {
        return row * GRID_SIZE + col;
    }

    /**
     * Returns total number of cells in the grid.
     */
    public static int getTotalCells() {
        return GRID_SIZE * GRID_SIZE;
    }

    /**
     * Placeholder: computes next cell position after dice roll.
     * Wraps around if exceeds total grid cells.
     */
    public static int getNextPosition(int currentPosition, int steps) {
        int total = getTotalCells();
        return (currentPosition + steps) % total;
    }
}
