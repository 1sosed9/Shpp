package com.shpp.p2p.cs.vsosiedko.assignment2;

import java.awt.*;

public class Assignment2Part6 extends Assignment2ext {

    /**
     * It draws the caterpillar in the order specified in the task. Constants can be used to adjust the size of the caterpillar's elements.
     */
    private static final int PARTS_OF_CATERPILLAR = 12;
    private static final int PART_OF_CATERPILLAR_SIZE = 70;
    private static final Color CARDINAL_RED = new Color(196, 30, 58);
    private static final Color DARK_GREEN = new Color(34, 139, 34);


    @Override
    public void run() {
        createCaterpillar();
    }

    private void createCaterpillar() {
        // We create one-tenth of the caterpillar's size, in order to subsequently calculate six-tenths and three-tenths.
        double oneTenOfTheCaterpillar = PART_OF_CATERPILLAR_SIZE / 10.0;
        // This value will be used to offset the caterpillar elements along the X-axis.
        double sixTenthsOfTheCaterpillar = oneTenOfTheCaterpillar * 6;
        // This value will be used to offset the caterpillar elements along the Y-axis.
        double threeTenthsOfTheCaterpillar = oneTenOfTheCaterpillar * 3;
        // Formula for calculating the caterpillar width. This need to center the caterpillar along the X-axis.
        double caterpillarWidth = sixTenthsOfTheCaterpillar * (PARTS_OF_CATERPILLAR - 1) + PART_OF_CATERPILLAR_SIZE;
        // Formula for calculating the caterpillar height. This need to center the caterpillar along the Y-axis.
        double caterpillarHeight = PARTS_OF_CATERPILLAR != 1 ? PART_OF_CATERPILLAR_SIZE + threeTenthsOfTheCaterpillar : PART_OF_CATERPILLAR_SIZE;
        for (int i = 0; i < PARTS_OF_CATERPILLAR; i++) {
            /* The remainder from division is used to change the position of a caterpillar segment element every single iteration. */
            if (i % 2 == 0) {
                createCircle(calculateTheInitialPositionX(i, sixTenthsOfTheCaterpillar, getWidth(), caterpillarWidth), calculateTheInitialPositionY(getHeight(), caterpillarHeight), PART_OF_CATERPILLAR_SIZE, CARDINAL_RED, DARK_GREEN);
            } else {
                createCircle(calculateTheInitialPositionX(i, sixTenthsOfTheCaterpillar, getWidth(), caterpillarWidth), calculateTheInitialPositionY(getHeight(), caterpillarHeight) - threeTenthsOfTheCaterpillar, PART_OF_CATERPILLAR_SIZE, CARDINAL_RED, DARK_GREEN);
            }
        }
    }

    // Method for centering the caterpillar.
    private double calculateTheInitialPositionX(int count, double displacementOfTheElementX, double windowWith, double caterpillarWidth) {
        return (count * displacementOfTheElementX + windowWith / 2) - (caterpillarWidth / 2);
    }

    // Method for centering the caterpillar.
    private double calculateTheInitialPositionY(double windowHeight, double caterpillarHeight) {
        return (windowHeight / 2) - (caterpillarHeight / 2);
    }
}
