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

    public void pegTop() throws Exception {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 8; j++) {
                turnAround();
            }
            say("набридло бути роботом-пилососом, сьогодні я - дзиґа!");
        }
    }

    public void moveUntilWall() throws Exception {
        while (frontIsClear()) {
            move();
        }
    }

    public void turnWest() throws Exception {
        while (notFacingWest()) {
            turnLeft();
        }
    }

    public void turnEast() throws Exception {
        while (notFacingEast()) {
            turnLeft();
        }
    }

    public void turnSouth() throws Exception {
        while (notFacingSouth()) {
            turnLeft();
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

    public void putOneBeeperInTheCell() throws Exception {
        collectAllBeepersInTheCell();
        putBeeper();
    }

    public void collectBeepersLine() throws Exception {
        while (frontIsClear()) {
            collectAllBeepersInTheCell();
            move();
        }
        collectAllBeepersInTheCell(); /* Calling this method for a single cell or for the last cell */
    }

    public void collectBeepersLineRecursion() throws Exception {
        collectAllBeepersInTheCell();
        if (frontIsClear()) {
            move();
            collectBeepersLineRecursion();
        }
    }

    public void putOneBeeperAllLine() throws Exception {
        putOneBeeperInTheCell();
        while (frontIsClear()) {
            move();
            putOneBeeperInTheCell();
        }
    }

    public void putOneBeeperInEmptyCell() throws Exception {
        if ( noBeepersPresent()) {
            putBeeper();
        }
    }

}
