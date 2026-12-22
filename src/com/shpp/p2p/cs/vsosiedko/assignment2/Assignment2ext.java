package com.shpp.p2p.cs.vsosiedko.assignment2;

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

    protected GRect createRect(double x, double y, double width, double height, Color color, Color fillColor) {
        GRect rect = new GRect(x, y, width, height);
        rect.setColor(color);
        rect.setFillColor(fillColor);
        rect.setFilled(true);
        add(rect);
        return rect;
    }

}
