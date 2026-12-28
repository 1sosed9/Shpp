package com.shpp.p2p.cs.vsosiedko.assignment2;

import java.awt.*;

public class Assignment2Part3 extends Assignment2ext {
    /**
     * Draws a pawprint. The parameters should specify the upper-left corner of the
     * bounding box containing that pawprint.
     */
    static final double FIRST_TOE_OFFSET_X = 0;
    static final double FIRST_TOE_OFFSET_Y = 20;
    static final double SECOND_TOE_OFFSET_X = 30;
    static final double SECOND_TOE_OFFSET_Y = 0;
    static final double THIRD_TOE_OFFSET_X = 60;
    static final double THIRD_TOE_OFFSET_Y = 20;

    /**
     * The pos of the heel relative to the upper-left
     * corner of the pawprint.
     */
    static final double HEEL_OFFSET_X = 20;
    static final double HEEL_OFFSET_Y = 40;

    /**
     * Each toe is an oval with this width and height.
     */
    static final double TOE_WIDTH = 20;
    static final double TOE_HEIGHT = 30;

    /**
     * The heel is an oval with this width and height.
     */
    static final double HEEL_WIDTH = 40;
    static final double HEEL_HEIGHT = 60;

    /**
     * The default W and H of the window. These constants will tell Java to
     * create a window whose size is *approximately* given by these dimensions. You should
     * not directly use these constants in your program; instead, use getWidth() and
     * getHeight(), which return the *exact* width and height of the window.
     */
    public static final int APPLICATION_WIDTH = 270;
    public static final int APPLICATION_HEIGHT = 220;

    @Override
    public void run() {
        drawPaw(20, 20);
        drawPaw(180, 70);
    }

    /**
     * Creates a two-dimensional array containing the size and position values for the limb elements. It then iterates through the array, creating a limb element with the specified values during each iteration.
     */
    void drawPaw(double x, double y) {
        Oval[] pawCoordinatesAndSize = {new Oval(FIRST_TOE_OFFSET_X, FIRST_TOE_OFFSET_Y, TOE_WIDTH, TOE_HEIGHT), new Oval(SECOND_TOE_OFFSET_X, SECOND_TOE_OFFSET_Y, TOE_WIDTH, TOE_HEIGHT), new Oval(THIRD_TOE_OFFSET_X, THIRD_TOE_OFFSET_Y, TOE_WIDTH, TOE_HEIGHT), new Oval(HEEL_OFFSET_X, HEEL_OFFSET_Y, HEEL_WIDTH, HEEL_HEIGHT)};
        for (Oval oval : pawCoordinatesAndSize) {
            createOval(oval.getX() + x, oval.getY() + y, oval.getWidth(), oval.getHeight(), Color.BLACK, Color.BLACK);
        }
    }
}
