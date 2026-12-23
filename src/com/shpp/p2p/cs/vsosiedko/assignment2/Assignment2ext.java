package com.shpp.p2p.cs.vsosiedko.assignment2;

import acm.graphics.GLabel;
import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment2ext extends WindowProgram {

    protected GOval createCircle(double x, double y, double diameter, Color color, Color fillColor) {
        GOval circle = new GOval(x, y, diameter, diameter);
        circle.setColor(color);
        circle.setFillColor(fillColor);
        circle.setFilled(true);
        add(circle);
        return circle;
    }

    protected GOval createOval(double x, double y, double width, double height, Color color, Color fillColor) {
        GOval oval = new GOval(x, y, width, height);
        oval.setColor(color);
        oval.setFillColor(fillColor);
        oval.setFilled(true);
        add(oval);
        return oval;
    }

    protected GLabel createLabel(String s) {
        GLabel label = new GLabel(s);
        add(label);
        return label;
    }

    protected GRect createRect(double x, double y, double width, double height, Color color, Color fillColor) {
        GRect rect = new GRect(x, y, width, height);
        rect.setColor(color);
        rect.setFillColor(fillColor);
        rect.setFilled(true);
        add(rect);
        return rect;
    }

}
