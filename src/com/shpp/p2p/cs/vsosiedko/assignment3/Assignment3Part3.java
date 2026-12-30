package com.shpp.p2p.cs.vsosiedko.assignment3;

import com.shpp.cs.a.console.TextProgram;

/**
 * A program that calculates a number raised to an integer power.
 * Supports positive, negative and zero exponents.
 */
public class Assignment3Part3 extends TextProgram {
    /**
     * The base number used for exponentiation.
     */
    private static final double BASE = 10;
    /**
     * The exponent to which the base number is raised.
     */
    private static final double EXPONENT = 20;

    /**
     * Starts the program and calculates the power of the specified number.
     */
    @Override
    public void run() {
        raiseToPower(BASE, EXPONENT);
    }

    /**
     * Checks special cases and delegates the calculation
     * to the appropriate method.
     *
     * @param base     the number to be raised to a power
     * @param exponent the exponent
     * @return the calculated result
     */
    private double raiseToPower(double base, double exponent) {
        if (base == 0) {
            println(0);
            return 0;
        } else if (exponent == 0) {
            println(1);
            return 1;
        } else {
            return calculateIntegerPow(base, exponent);
        }
    }

    /**
     * Calculates a number raised to a positive or negative integer power.
     * Negative exponents are handled by calculating the reciprocal
     * of the corresponding positive power.
     *
     * @param base     the number to be raised to a power
     * @param exponent the integer exponent
     * @return the calculated result
     */
    private double calculateIntegerPow(double base, double exponent) {
        if (exponent == -1) {
            base = 1 / base;
        } else if (exponent < 0) {
            exponent *= -1;
            base = calculatePow(base, exponent);
            base = 1 / base;

        } else {
            base = calculatePow(base, exponent);
        }
        println(base);
        return base;
    }

    /**
     * Calculates a positive integer power using repeated multiplication.
     *
     * @param base     the number to be multiplied
     * @param exponent the positive integer exponent
     * @return the result of raising the base to the specified power
     */
    private double calculatePow(double base, double exponent) {
        double multiplier = base;
        for (int i = 0; i < exponent - 1; i++) {
            base *= multiplier;
        }
        return base;
    }
}