package com.shpp.p2p.cs.vsosiedko.assignment2;

import acm.graphics.GLabel;
import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * A helper class for creating various geometric shapes.
 */
public class Assignment2ext extends WindowProgram {

    /**
     * Creates and returns a circle based on the provided arguments.
     */
    protected GOval createCircle(double x, double y, double diameter, Color color, Color fillColor) {
        GOval circle = new GOval(x, y, diameter, diameter);
        circle.setColor(color);
        circle.setFillColor(fillColor);
        circle.setFilled(true);
        add(circle);
        return circle;
    }

    /**
     * Creates and returns an oval based on the provided arguments.
     */
    protected GOval createOval(double x, double y, double width, double height, Color color, Color fillColor) {
        GOval oval = new GOval(x, y, width, height);
        oval.setColor(color);
        oval.setFillColor(fillColor);
        oval.setFilled(true);
        add(oval);
        return oval;
    }

    /**
     * Creates and returns a label based on the provided arguments.
     */
    protected GLabel createLabel(String s) {
        GLabel label = new GLabel(s);
        add(label);
        return label;
    }

    /**
     * Creates and returns a rect based on the provided arguments.
     */
    protected GRect createRect(double x, double y, double width, double height, Color color, Color fillColor) {
        GRect rect = new GRect(x, y, width, height);
        rect.setColor(color);
        rect.setFillColor(fillColor);
        rect.setFilled(true);
        add(rect);
        return rect;
    }

    protected double findYCenterForElement(double elementHeight) {
        return (getHeight() / 2.0) - (elementHeight / 2);
    }

    protected double findXCenterForElement(double elementWidth) {
        return (getWidth() / 2.0) - (elementWidth / 2);
    }

}
