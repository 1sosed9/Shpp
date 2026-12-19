package com.shpp.p2p.cs.vsosiedko.assignment1;

public class NuclearReactor extends SuperKarel {
    @Override
    public void run() throws Exception {
        cleanOneElementOfReactor();
        while (frontIsClear()) {
            move();
            cleanOneElementOfReactor();
        }
    }

    private void cleanOneElementOfReactor() throws Exception {
        if (noBeepersPresent()) {
            cleanLeftAndReturnCenterCell();
            cleanRightAndReturnCenterCell();
        }
    }

    private void cleanLeftAndReturnCenterCell() throws Exception {
        if (leftIsClear()) {
            stepToTheLeft();
            collectAllBeepersInTheCell();
            stepToTheRight();
        }
    }

    private void cleanRightAndReturnCenterCell() throws Exception {
        if (rightIsClear()) {
            stepToTheRight();
            collectAllBeepersInTheCell();
            stepToTheLeft();
        }
    }
}
