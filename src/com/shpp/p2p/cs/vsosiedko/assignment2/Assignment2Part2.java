package com.shpp.p2p.cs.vsosiedko.assignment2;

import java.awt.*;

/**
 * A program that creates a white rectangle that is superimposed on several circles.
 * You can also change the values of the constants to work with programs with different sizes of objects on the canvas.
 */
public class Assignment2Part2 extends Assignment2ext {
    /**
     * The width of the window in which the program is displayed.
     */
    public static final int APPLICATION_WIDTH = 300;
    /**
     * The height of the window in which the program is displayed.
     */
    public static final int APPLICATION_HEIGHT = 300;
    /**
     * Height and width of the circles.
     */
    public static final double CIRCLE_DIAMETER = 50;
    /**
     * Radius for circles.
     */
    public static final double CIRCLE_RADIUS = CIRCLE_DIAMETER / 2;

    @Override
    public void run() {
        createCirclesAtTheCornersOfCanvas();
        createWhiteRectWhichSuperimposedOnCircles();
    }

    /**
     * It creates a white rectangle that is overlaid on the circles. The dimensions of the rectangle are determined relative to the size of the canvas and the size of the circles. If we change the size of the circles in the constants, the rectangle will automatically adjust its own size.
     */
    private void createWhiteRectWhichSuperimposedOnCircles() {
        final double rectWidth = getWidth() - CIRCLE_DIAMETER;
        final double rectHeight = getHeight() - CIRCLE_DIAMETER;
        createRect(CIRCLE_RADIUS, CIRCLE_RADIUS, rectWidth, rectHeight, Color.WHITE, Color.WHITE);

    }

    /**
     * Creates 4 circles at the corners of the canvas. Within the loops, the positions of the circles are determined by multiplying the counter by the canvas width and height, minus the diameter of the circle.
     */
    private void createCirclesAtTheCornersOfCanvas() {
        createTwoCirclesByCorners(getWidth() - CIRCLE_DIAMETER, 0);
        createTwoCirclesByCorners(getWidth() - CIRCLE_DIAMETER, getHeight() - CIRCLE_DIAMETER);

    }

    /**
     * Creates 2 circles at the corners based on the specified coordinates, taking the counter into account.
     */
    private void createTwoCirclesByCorners(double positionX, double positionY) {
        for (int i = 0; i < 2; i++) {
            createCircle(positionX * i, positionY, CIRCLE_DIAMETER, Color.BLACK, Color.BLACK);
        }
    }
}