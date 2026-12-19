package com.shpp.p2p.cs.vsosiedko.assignment1;

public class Assignment1Part3 extends SuperKarel {
    @Override
    public void run() throws Exception {
        chessboard();
    }
    /* This method created with recursion and put beepers on two lines. */
    private void chessboard() throws Exception {
       putBeepersEveryOtherOneAllLine();
       stepOnTopLineAndPutBeepers();
       if (rightIsClear()) { // Check for, can we go to the top row
           if (leftIsClear()) { // This check for odd heights
               stepToTheRight();
               turnAround();
               chessboard();
           }
       }
    }

    private void stepOnTopLineAndPutBeepers() throws Exception {
        if (leftIsClear()) { // Checking whether we can move to the row above
            if (beepersPresent()) { // We are checking which square to place the first beeper on
                stepToTheLeft();
                turnAround();
                if (frontIsClear()) {
                    move();
                    putBeepersEveryOtherOneAllLine();
                }
            } else {
                stepToTheLeft();
                turnAround();
                putBeepersEveryOtherOneAllLine();
            }
        }
    }

    private void putBeepersEveryOtherOneAllLine() throws Exception {
        putBeeper(); // According to the problem's requirements, there must always be a beeper in the first cell
        while (frontIsClear()) {
            move();
            if (frontIsClear()) {
                move();
                putBeeper();
            }
        }
    }
}
