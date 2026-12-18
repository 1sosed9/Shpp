package com.shpp.p2p.cs.vsosiedko.assignment1;

public class Assignment1Part1 extends SuperKarel {
    @Override
    public void run() throws Exception {
        /* Karel moves along the entire horizontal line and places beepers on every 4th square. */
        putBeepersBottomHorizontalLine();
        turnAround();
        /* an algorithm that returns Karel to the start and places beepers in the columns. */
        putBeepersByColumns();
    }

    private void putBeepersByColumns() throws Exception {
        /* This while created for move Karel to start. */
        while (frontIsClear()) {
            /* If he encounters a beeper, his task is to place beepers upwards along the column until he hits a wall and go to back. */
            if (beepersPresent()) {
                turnNorth();
                putBeepersOneColumnAndGoBack();
            }
            move();
        }
        /* This two method for last column. Because while finished, when Karel came to the wall. */
        turnNorth();
        putBeepersOneColumnAndGoBack();
    }

    private void putBeepersOneColumnAndGoBack() throws Exception {
        /* Go by column and put beepers in empty cell. After go to back. */
            while (frontIsClear()) {
                move();
                putOneBeeperInEmptyCell();
            }
            turnAround();
            moveUntilWall();
            turnRight();
    }

    private void putBeepersBottomHorizontalLine() throws Exception {
        /* In first cell always be a beeper. */
        putOneBeeperInEmptyCell();
        /* While for constant movement Karel until wall. */
        while (frontIsClear()) {
            /* On every 4 cell put beeper. */
            for (int i = 0; i < 4; i++) {
                if (frontIsClear()) {
                    move();
                }
            }
            putOneBeeperInEmptyCell();
        }
    }
}
