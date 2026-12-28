package com.shpp.p2p.cs.vsosiedko.assignment2;

import acm.graphics.GLabel;

import java.awt.*;

/**
 * It draws the flag of Belgium in the center of the window and positions it there as well. The program also displays the name of the flag in the bottom-right corner.
 */
public class Assignment2Part4 extends Assignment2ext {
    /**
     * The width of the entire flag.
     */
    private static final double FLAG_WIDTH = 200;
    /**
     * The height of the entire flag.
     */
    private static final double FLAG_HEIGHT = 100;
    /**
     * The name of the flag, which is displayed in the bottom-right corner.
     */
    private static final String LABEL = "Flag of Belgium";

    /**
     * The colors of the flag are stored in this array.
     */
    private static final Color[] FLAG_COLORS = {Color.BLACK, Color.YELLOW, Color.RED};

    @Override
    public void run() {
        createBelgianFlag();
        createLabelBottomRightCorner();
    }

    /**
     * Creates the flag of Belgium.
     */
    private void createBelgianFlag() {
        // The width of one flag element is the width of the entire flag divided by the number of flag elements.
        final double stripeWidth = FLAG_WIDTH / FLAG_COLORS.length;
        for (int i = 0; i < FLAG_COLORS.length; i++) {
            createRect((i * stripeWidth) + findXCenterForElement(FLAG_WIDTH), findYCenterForElement(FLAG_HEIGHT), stripeWidth, FLAG_HEIGHT, FLAG_COLORS[i], FLAG_COLORS[i]);
        }
    }

    /**
     * Creates an inscription in the bottom-right corner.
     */
    private void createLabelBottomRightCorner() {
        GLabel label = createLabel(LABEL);
        double descent = label.getDescent();
        label.setLocation(getWidth() - label.getWidth(), getHeight() - descent);
    }
}
