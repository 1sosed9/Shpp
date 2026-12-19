package com.shpp.p2p.cs.vsosiedko.assignment2;

import com.shpp.cs.a.console.TextProgram;

public class Assignment2Part1 extends TextProgram{
    @Override
    public void run() {
        double a = readDouble("Please enter a: ");
        double b = readDouble("Please enter b: ");
        double c = readDouble("Please enter c: ");
        println( calculateRootsQuadraticEquation(a,b,c));
    }
    private double calculateRootsQuadraticEquation(double a, double b, double c) {
        double discriminant = calculateDiscriminant(a,b,c);
        return a + b + c;
    }

    private double calculateDiscriminant(double a, double b, double c) {

    }
}
