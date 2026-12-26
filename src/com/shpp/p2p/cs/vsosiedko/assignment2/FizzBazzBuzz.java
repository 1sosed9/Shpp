package com.shpp.p2p.cs.vsosiedko.assignment2;

import com.shpp.cs.a.console.TextProgram;

public class FizzBazzBuzz extends TextProgram {
    @Override
    public void run() {
        double numFromUser = readInt("Please enter any number: ");
        if (numFromUser == 0) {
            println("Buzz");
        } else {
            for (int i = 0; i < numFromUser; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    println("Buzz");
                } else if (i % 3 == 0) {
                    println("Fizz");
                } else if (i % 5 == 0) {
                    println("Bazz");
                } else {
                    println(i);
                }
            }
        }
    }
}
