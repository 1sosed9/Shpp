package com.shpp.p2p.cs.vsosiedko.assignment2;

import acm.graphics.GLabel;

import java.awt.*;

/**
 * It draws the flag of Belgium in the center of the window and positions it there as well. The program also displays the name of the flag in the bottom-right corner.
 */
public class Assignment2Part4 extends Assignment2ext {
    private static final double FLAG_WIDTH = 200;
    private static final double FLAG_HEIGHT = 100;
    private static final String LABEL = "Flag of Belgium";

    private static

    final Color[] FLAG_COLORS = {
            Color.BLACK, Color.YELLOW, Color.RED
    };

    @Override
    public void run() {
        createBelgianFlag();
        createLabelBottomRightCorner();
    }

    private void createBelgianFlag() {
        // The width of one flag element is the width of the entire flag divided by the number of flag elements.
        final double stripeWidth = FLAG_WIDTH / FLAG_COLORS.length;
        for (int i = 0; i < FLAG_COLORS.length; i++) {
            createRect((i * stripeWidth) + ((double) getWidth() / 2 - FLAG_WIDTH / 2), (double) getHeight() / 2 - FLAG_HEIGHT / 2, stripeWidth, FLAG_HEIGHT, FLAG_COLORS[i], FLAG_COLORS[i]);
        }
    }

    private void createLabelBottomRightCorner() {
        GLabel label = createLabel(LABEL);
        double descent = label.getDescent();
        label.setLocation(getWidth() - label.getWidth(), getHeight() - descent);
    }
}
