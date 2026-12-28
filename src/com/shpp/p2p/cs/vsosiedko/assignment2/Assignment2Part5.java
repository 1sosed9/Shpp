package com.shpp.p2p.cs.vsosiedko.assignment2;

import java.awt.*;

/**
 * It draws a matrix of black squares centered on the screen. The number of rows and columns, as well as the spacing between the squares, can be adjusted using constants.
 */
public class Assignment2Part5 extends Assignment2ext {
    /**
     * The number of rows and columns in the grid, respectively.
     */
    private static final int NUM_ROWS = 6;
    private static final int NUM_COLS = 7;

    /**
     * The width and height of each box.
     */
    private static final double BOX_SIZE = 40;

    /**
     * The horizontal and vertical spacing between the boxes.
     */
    private static final double BOX_SPACING = 10;

    @Override
    public void run() {
        createMatrix();
    }

    /**
     * Calculates width and height of matrix and starts loop for build columns of matrix. At each iteration of the loop, it proceeds to create a new row.
     */
    private void createMatrix() {
        final double matrixWidth = (BOX_SIZE * NUM_COLS) + (BOX_SPACING * (NUM_COLS - 1));
        final double matrixHeight = (BOX_SIZE * NUM_ROWS) + (BOX_SPACING * (NUM_ROWS - 1));

        for (int i = 0; i < NUM_ROWS; i++) {
            createCols(matrixWidth, matrixHeight, i);
        }
    }

    /**
     * Creates one element of matrix at each iteration of the loop. Position X and Y for element using a special function.
     */
    private void createCols(double matrixWidth, double matrixHeight, int count) {
        for (int i = 0; i < NUM_COLS; i++) {
            createRect(calculateTheInitialPositionBox(i, getWidth(), matrixWidth), calculateTheInitialPositionBox(count, getHeight(), matrixHeight), BOX_SIZE, BOX_SIZE, Color.BLACK, Color.BLACK);
        }
    }

    /**
     * Calculates middle position of window for the matrix.
     */
    private double calculateTheInitialPositionBox(int count, double widthOrHeightWindow, double widthOrHeightMatrix) {
        return ((count * (BOX_SIZE + BOX_SPACING + 1)) + widthOrHeightWindow / 2) - (widthOrHeightMatrix / 2);
    }
}
