package com.shpp.p2p.cs.vsosiedko.assignment2;

import java.awt.*;

public class RobotFace extends Assignment2ext {
    private static final int HEAD_WIDTH = 150;
    private static final int HEAD_HEIGHT = 250;
    private static final int EYE_RADIUS = 10;
    private static final int MOUTH_WIDTH = 60;
    private static final int MOUTH_HEIGHT = 20;

    double headPositionX;
    double headPositionY;
    double oneFourthOfTheHeadWidth = HEAD_WIDTH / 4.0;
    double oneFourthOfTheHeadHeight = HEAD_HEIGHT / 4.0;

    @Override
    public void run() {
        createHead();
        createEyes();
        createMouth();
    }

    private double getHeadPositionX() {
        return headPositionX;
    }

    private double getHeadPositionY() {
        return headPositionY;
    }

    private void createMouth() {
        createRect(getHeadPositionX() + (HEAD_WIDTH / 2.0) - MOUTH_WIDTH / 2.0, getHeadPositionY() + HEAD_HEIGHT - oneFourthOfTheHeadHeight, MOUTH_WIDTH, MOUTH_HEIGHT, Color.BLACK, Color.BLACK);
    }

    private void createEyes() {
        createCircle(getHeadPositionX() + oneFourthOfTheHeadWidth - EYE_RADIUS, getHeadPositionY() + oneFourthOfTheHeadHeight - EYE_RADIUS, EYE_RADIUS * 2, Color.BLACK, Color.BLACK);
        createCircle(getHeadPositionX() + HEAD_WIDTH - oneFourthOfTheHeadWidth - EYE_RADIUS, getHeadPositionY() + oneFourthOfTheHeadHeight - EYE_RADIUS, EYE_RADIUS * 2, Color.BLACK, Color.BLACK);
    }

    private void createHead() {
        createRect(headPositionX = getWidth() / 2.0 - HEAD_WIDTH / 2.0, headPositionY = getHeight() / 2.0 - HEAD_HEIGHT / 2.0, HEAD_WIDTH, HEAD_HEIGHT, Color.BLACK, Color.WHITE);
    }

}
