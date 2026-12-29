package com.shpp.p2p.cs.vsosiedko.assignment3;

import com.shpp.cs.a.console.TextProgram;

import java.util.InputMismatchException;

/**
 * The program calculates whether the user has completed a sufficient number of workouts and spent enough time exercising to maintain good health. Constants can be used to adjust the required number of workouts and their duration.
 */
public class Assignment3Part1 extends TextProgram {

    /**
     * The minimum number of minutes for an effective cardiovascular training.
     */
    private static final int MINUTES_CARDIOVASCULAR_TRAINING = 30;
    /**
     * The minimum number of minutes for an effective blood pressure training.
     */
    private static final int MINUTES_BLOOD_PRESSURE_TRAINING = 40;
    /**
     * The required number of days per week for cardiovascular training.
     */
    private static final int NUMBER_TRAINING_NEEDED_CARDIOVASCULAR = 5;
    /**
     * The required number of days per week for blood pressure training.
     */
    private static final int NUMBER_TRAINING_NEEDED_BLOOD_PRESSURE = 3;
    /**
     * Total number of training days.
     */
    private static final int DAYS_OF_TRAINING = 7;
    /**
     * The part of the string for cardiovascular that is output at the end of the program's execution.
     */
    private static final String NAME_CARDIOVASCULAR_TRAINING = "Cardiovascular health:\n";
    /**
     * The part of the string for blood pressure that is output at the end of the program's execution.
     */
    private static final String NAME_BLOOD_PRESSURE_TRAINING = "Blood pressure:\n";
    /**
     * The second part of the string for cardiovascular that is output at the end of the program's execution.
     */
    private static final String OUTPUT_SUCCESSFUL_CARDIOVASCULAR_TRAINING = NAME_CARDIOVASCULAR_TRAINING +
            "  Great job! You've done enough exercise for cardiovascular health.";
    /**
     * The second part of the string for blood pressure that is output at the end of the program's execution.
     */
    private static final String OUTPUT_SUCCESSFUL_BLOOD_PRESSURE_TRAINING = NAME_BLOOD_PRESSURE_TRAINING +
            "  Great job! You've done enough exercise to keep a low blood pressure.";

    @Override
    public void run() {
        /* The `try` block is designed to prevent the user from entering invalid values for the number of minutes spent training. */
        try {
            collectTrainingsData();
            int cardiovascularCompletedTrain = countNumOfCompletedTrain(MINUTES_CARDIOVASCULAR_TRAINING);
            int bloodPressureCompletedTrain = countNumOfCompletedTrain(MINUTES_BLOOD_PRESSURE_TRAINING);
            outputTheResult(cardiovascularCompletedTrain, bloodPressureCompletedTrain);
        } catch (InputMismatchException e) {
            println("You input invalid data. Please restart the program and enter integers!");
        }

    }

    /**
     * Calculates and displays the final result on the screen.
     *
     * @param cardiovascularCompletedTrain number of completed cardiovascular trainings.
     * @param bloodPressureCompletedTrain  number of completed blood pressure trainings.
     */
    private void outputTheResult(int cardiovascularCompletedTrain, int bloodPressureCompletedTrain) {

        if (cardiovascularCompletedTrain >= NUMBER_TRAINING_NEEDED_CARDIOVASCULAR) {
            println(OUTPUT_SUCCESSFUL_CARDIOVASCULAR_TRAINING);
        } else {
            println(outputCountIncompleteTrainings(NUMBER_TRAINING_NEEDED_CARDIOVASCULAR, cardiovascularCompletedTrain, NAME_CARDIOVASCULAR_TRAINING));
        }

        if (bloodPressureCompletedTrain >= NUMBER_TRAINING_NEEDED_BLOOD_PRESSURE) {
            println(OUTPUT_SUCCESSFUL_BLOOD_PRESSURE_TRAINING);
        } else {
            println(outputCountIncompleteTrainings(NUMBER_TRAINING_NEEDED_BLOOD_PRESSURE, bloodPressureCompletedTrain, NAME_BLOOD_PRESSURE_TRAINING));
        }
    }

    /**
     * Creates a message about the number of trainings still needed.
     *
     * @param numberTrainingNeededForCompleted required number of trainings.
     * @param completedTrain                   number of trainings already completed.
     * @param trainingName                     name of the training type.
     * @return message describing how many more trainings are needed.
     */
    private String outputCountIncompleteTrainings(int numberTrainingNeededForCompleted, int completedTrain, String trainingName) {
        return trainingName +
                "  You needed to train hard for at least " + (numberTrainingNeededForCompleted - completedTrain) + " more day(s) a week!";
    }

    /**
     * Counts the number of completed trainings that meet the required time.
     *
     * @param requiredTime minimum training duration required for completion.
     * @return number of trainings that meet the required time.
     */
    private int countNumOfCompletedTrain(int requiredTime) {
        int completedTrain = 0;
        for (Training training : Training.trainings) {
            if (training.getDuration() >= requiredTime) {
                completedTrain += 1;
            }
        }
        return completedTrain;
    }

    /**
     * Collects daily training data from the user and creates a Training object for each day.
     * Repeats the input process for the specified number of training days.
     */
    private void collectTrainingsData() {
        for (int day = 1; day <= DAYS_OF_TRAINING; day++) {
            int dailyTrainingTime = readInt("How many minutes did you do on day " + day + "? ");
            new Training(day, dailyTrainingTime);
        }
    }
}
