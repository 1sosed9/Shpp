package com.shpp.p2p.cs.vsosiedko.assignment1;

public class Assignment1Part2 extends SuperKarel {
    @Override
    public void run() throws Exception {
        putTwoBeepersEdges();
        moveBeepersToCenter();
    }

    private void moveBeepersToCenter() throws Exception {
        if (frontIsClear()) {
            move();
            if (beepersPresent()) {
                pickBeeper();
                turnAround();
                move();
                putOneBeeperInEmptyCell(); // I place two beepers in the middle cell; to prevent this, I need a check.
            }
            moveBeepersToCenter(); // Use recursion for constant movement Karel.
        }
    }

    /* This method places two beepers in the bottom corners and turns Karel to face the start. */
    private void putTwoBeepersEdges() throws Exception {
        putBeeper();
        moveUntilWall();
        putOneBeeperInEmptyCell(); // Use this method, because I need check for world with 1 cell.
        turnAround();
    }
}
