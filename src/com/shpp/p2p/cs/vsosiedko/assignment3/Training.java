package com.shpp.p2p.cs.vsosiedko.assignment3;

import java.util.ArrayList;

/**
 * Represents a training session and stores all created training objects.
 */
public class Training {
    int day;
    int duration;
    /**
     * Stores all created Training objects.
     */
    protected static final ArrayList<Training> trainings = new ArrayList<>();

    /**
     * Creates a training session and automatically adds it to the trainings list.
     *
     * @param day      the day on which was training.
     * @param duration the duration of the training in minutes.
     */
    protected Training(int day, int duration) {
        this.day = day;
        this.duration = duration;
        trainings.add(this);
    }

    /**
     * Returns the duration of the training session.
     *
     * @return the training duration in minutes
     */
    protected int getDuration() {
        return duration;
    }

    /**
     * Returns a string representation of the training session.
     *
     * @return a string containing the training day and duration
     */
    @Override
    public String toString() {
        return "Day: " + day + ", Duration: " + duration;
    }
}
