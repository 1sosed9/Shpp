package com.shpp.p2p.cs.vsosiedko.assignment2;

import com.shpp.cs.a.console.TextProgram;

import java.util.InputMismatchException;

/**
 * This program solves a quadratic equation. It takes value for the variables from the user. It also checks that the variable "a" is not equal to 0.
 */
public class Assignment2Part1 extends TextProgram {
    @Override
    public void run() {
        // I am using a try-catch construct to handle errors in case the user enters the wrong data type.
        try {
            double a = readDouble("Please enter a: ");
            while (a == 0) { // In a quadratic equation, 'a' cannot be equal to 0.
                a = readDouble("Variable 'a' cannot be 0, please enter another number: ");
            }
            double b = readDouble("Please enter b: ");
            double c = readDouble("Please enter c: ");
            calculateRootsQuadraticEquation(a, b, c);
        } catch (InputMismatchException e) {
            println("You enter not number, please update program!");
        }
    }

    /**
     * Method for solving a quadratic equation.
     */
    private void calculateRootsQuadraticEquation(double a, double b, double c) {
        double discriminant = calculateDiscriminant(a, b, c);
        double x;
        double x1;
        double x2;
        if (discriminant > 0) {
            // I am adding parentheses to ensure the correct order of operations.
            x1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            x2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            println("There are two roots: " + x1 + " and " + x2);
        } else if (discriminant == 0) {
            x = (-b) / (2 * a);
            if (x == -0) {
                x = 0;
            }
            println("There is one root: " + x);
        } else {
            println("There are no real roots");
        }
    }

    /**
     * Calculate discriminant by formula.
     */
    private double calculateDiscriminant(double a, double b, double c) {
        return Math.pow(b, 2) - 4 * a * c;
    }
}
