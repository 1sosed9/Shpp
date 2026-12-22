package com.shpp.p2p.cs.vsosiedko.assignment1;

import com.shpp.karel.KarelTheRobot;

public class SuperKarel extends KarelTheRobot {

    public void turnRight() throws Exception {
        turnLeft();
        turnLeft();
        turnLeft();
    }

    public void turnAround() throws Exception {
        turnLeft();
        turnLeft();
    }

    public void stepToTheLeft() throws Exception {
        turnLeft();
        move();
        turnRight();

    } public void stepToTheRight() throws Exception {
        turnRight();
        move();
        turnLeft();
    }

    public void moveUntilWall() throws Exception {
        while (frontIsClear()) {
            move();
        }
    }

    public void turnNorth() throws Exception {
        while (notFacingNorth()) {
            turnLeft();
        }
    }


    public void collectAllBeepersInTheCell() throws Exception {
        while (beepersPresent()) {
            pickBeeper();
        }
    }

    public void putOneBeeperInEmptyCell() throws Exception {
        if ( noBeepersPresent()) {
            putBeeper();
        }
    }

}
