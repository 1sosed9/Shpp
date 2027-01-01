package com.shpp.p2p.cs.vsosiedko.assignment3;

import com.shpp.cs.a.console.TextProgram;

import java.math.BigDecimal;

/**
 * A program that calculates a number raised to an integer power.
 * Supports positive, negative and zero exponents.
 */
public class Assignment3Part3 extends TextProgram {
    /**
     * The base number used for exponentiation.
     */
    private static final double BASE = 7;
    /**
     * The exponent to which the base number is raised.
     */
    private static final double EXPONENT = 4.4;

    @Override
    public void run() {
        raiseToPower(BASE, EXPONENT);
    }

    /**
     * Determines which method should be used to calculate the power.
     *
     * @param base     the base number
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
        } else if (exponent % 1 == 0) {
            return calculateIntegerPow(base, exponent);
        } else {
            return calculateNotIntegerPow(base, exponent);
        }
    }

    /**
     * Calculates a number raised to a fractional power.
     * Converts the fractional exponent into a fraction
     * and calculates the corresponding root.
     *
     * @param base     the base number
     * @param exponent the fractional exponent
     * @return the calculated result
     */
    private double calculateNotIntegerPow(double base, double exponent) {
        // Remember whether the exponent is negative.
        boolean isNegative = exponent < 0;

        // Work with the absolute value of the exponent.
        exponent = exponent < 0 ? exponent * -1 : exponent;

        // Convert the exponent to BigDecimal to determine
        // the number of decimal places.
        BigDecimal decimal = BigDecimal.valueOf(exponent);
        double decimalPlaces = decimal.scale();
        double result = getResultForNotIntPow(base, exponent, decimalPlaces);
        if (isNegative) {
            result = 1 / result;
        }
        println(result);
        return result;
    }

    /**
     * Calculates a number raised to a noninteger power by converting the exponent
     * into a fraction and applying the corresponding root calculation.
     *
     * <p>For example, an exponent of 2.5 is converted into the fraction 5/2,
     * so the calculation becomes the square root of the base raised to the fifth power.</p>
     *
     * @param base the base number
     * @param exponent the noninteger exponent
     * @param decimalPlaces the number of decimal places in the exponent,
     *                      used to determine the denominator
     * @return the result of raising the base to the given noninteger exponent
     */
    private double getResultForNotIntPow(double base, double exponent, double decimalPlaces) {
        int multiplier = 10;
        int denominator = 10;

        // Build the denominator according to the number
        // of decimal places in the exponent.
        for (int i = 1; i < decimalPlaces; i++) {
            denominator *= multiplier;
        }

        // Convert the decimal exponent into a fraction
        int numerator = (int) (denominator * exponent);

        // Find the greatest common divisor to simplify the fraction.
        int gcd = findGCD(numerator, denominator);
        numerator /= gcd;
        denominator /= gcd;

        // Raise the base to the numerator.
        double basePowerNumerator = calculatePow(base, numerator);

        // Calculate the denominator-th root of the result.
        return calculateSqrt(basePowerNumerator, denominator);
    }

    /**
     * Finds the greatest common divisor (GCD) of two integers
     * using the Euclidean algorithm.
     *
     * @param a the first integer
     * @param b the second integer
     * @return the greatest common divisor
     */
    private int findGCD(int a, int b) {
        a = a < 0 ? a * -1 : a;
        b = b < 0 ? b * -1 : b;

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    /**
     * Calculates the nth root of a number using Newton's method.
     *
     * @param number the number from which to extract the root
     * @param degree the degree of the root
     * @return the calculated root
     */
    private double calculateSqrt(double number, int degree) {
        // Set the initial approximation.
        double result = number;

        // Repeat the approximation process until convergence
        // or until the maximum number of iterations is reached.
        for (int i = 0; i < 1000; i++) {

            // Calculate the current approximation raised
            // to the power of (degree - 1).
            double power = 1;
            for (int j = 0; j < degree - 1; j++) {
                power *= result;
            }

            // Calculate a new approximation using Newton's method.
            double newResult = ((degree - 1) * result + number / power) / degree;

            // Check whether the difference between approximations
            // is smaller than the required precision.
            if (newResult - result < 0.000000001 && result - newResult < 0.000000001) {
                return newResult;
            }
            result = newResult;
        }
        return result;
    }

    /**
     * Calculates a number raised to an integer power.
     * Handles negative exponents by calculating the reciprocal.
     *
     * @param base     the base number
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
     * Calculates a number raised to a positive integer power
     * using repeated multiplication.
     *
     * @param base     the base number
     * @param exponent the positive integer exponent
     * @return the calculated result
     */
    private double calculatePow(double base, double exponent) {
        double multiplier = base;
        for (int i = 0; i < exponent - 1; i++) {
            base *= multiplier;
        }
        return base;
    }
}
