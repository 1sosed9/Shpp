package com.shpp.p2p.cs.vsosiedko.assignment3;

import java.awt.*;

/**
 * A program that draws a pyramid made of rectangular bricks.
 * Each row contains one fewer brick than the row below it.
 */
public class Assignment3Part4 extends Assignment3ext {
    /** Height of each brick in pixels. */
    private static final int BRICK_HEIGHT = 25;
    /** Width of each brick in pixels. */
    private static final int BRICK_WIDTH = 50;
    /** Number of bricks in the bottom row of the pyramid. */
    private static final int BRICKS_IN_BASE = 10;

    /**
     * Starts the program and creates the brick pyramid.
     */
    @Override
    public void run() {
        createPyramid();
    }

    /**
     * Draws a pyramid consisting of rectangular bricks.
     *
     * The pyramid is built from the bottom row to the top.
     * Each new row contains one fewer brick and is centered
     * relative to the previous row.
     *
     * The bricks are drawn in red with black outlines.
     */
    private void createPyramid() {
        // Calculate the initial width of the pyramid
        int pyramidWidth = BRICK_WIDTH * BRICKS_IN_BASE;
        // Set the initial number of bricks in the bottom row
        int numberOfBricks = BRICKS_IN_BASE;

        // Iterate through all rows of the pyramid
        for (int i = 0; i < BRICKS_IN_BASE; i++) {
            // Draw all bricks in the current row
            for (int j = 0; j < numberOfBricks; j++) {
                createRect((j * BRICK_WIDTH) + findXCenterForElement(pyramidWidth), (getHeight() - BRICK_HEIGHT) - (i * BRICK_HEIGHT), BRICK_WIDTH, BRICK_HEIGHT, Color.BLACK, Color.RED);
            }
            // Decrease the pyramid width for the next row
            pyramidWidth -= BRICK_WIDTH;
            // Decrease the number of bricks for the next row
            numberOfBricks -= 1;

        }
    }
}
