package com.shpp.p2p.cs.vsosiedko.assignment3;

import com.shpp.cs.a.console.TextProgram;

import java.util.InputMismatchException;

/**
 * This program implements counting.
 * It asks the user to enter a positive integer and repeatedly applies
 * the following rules until the number becomes 1:
 * - If the number is even, divide it by 2.
 * - If the number is odd, multiply it by 3 and add 1.
 */
public class Assignment3Part2 extends TextProgram {
    /**
     * Reads a positive integer from the user and starts the Collatz sequence.
     * Handles invalid input by displaying an error message and ending the program.
     */
    @Override
    public void run() {
        int n;
        do {
            try {
                n = readInt("Enter a number: ");

                if (n <= 0) {
                    println("Enter an integer greater than 0!");
                }
            } catch (InputMismatchException e) {
                println("You input invalid numeric. You need to enter an integer greater than 0! Please update program!");
                return;
            }

        } while (n <= 0);

        startLoopForCounting(n);
        println("finished!");

    }

    /**
     * It starts a loop and performs calculations according to the task until n becomes 1.
     *
     * @param n the positive integer from which the sequence starts.
     */
    private void startLoopForCounting(int n) {
        do {
            if (n % 2 == 0) {
                println(n + " is even so I take half: " + (n / 2));
                n /= 2;
            } else {
                println(n + " is odd so I make 3n + 1: " + (3 * n + 1));
                n = 3 * n + 1;
            }

        } while (n != 1);
    }
}
