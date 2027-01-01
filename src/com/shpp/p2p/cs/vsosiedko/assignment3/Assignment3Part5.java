package com.shpp.p2p.cs.vsosiedko.assignment3;

import com.shpp.cs.a.console.TextProgram;

public class Assignment3Part5 extends TextProgram {

    /**
     * Represents the eagle side of the coin.
     */
    private static final int EAGLE = 1;
    /**
     * The target amount of money the player must earn to finish the game.
     */
    private static final int FINISH_GAME_MONEY = 20;

    @Override
    public void run() {
        bernoulliCasino();
    }

    /**
     * Simulates a series of coin toss games until the player's
     * total winnings reach the target amount.
     * Each game starts with a bid of $1. The bid doubles after
     * every eagle until tails appears.
     */
    private void bernoulliCasino() {
        int luckyPersonsMoney = 0;
        int bid = 1;
        int numberOfGames = 0;

        // Continue playing until the player reaches the target amount.
        while (luckyPersonsMoney < FINISH_GAME_MONEY) {

            // Play one game and get the amount won.
            int winnings = startTheGame(bid);
            numberOfGames += 1;
            luckyPersonsMoney += winnings;

            // Display the winnings from the current game and the total amount.
            println("This game, you earned $ " + winnings + "\n" + "Your total is $ " + luckyPersonsMoney);
        }
        // Display the total number of games played.
        println("It took " + numberOfGames + " games to earn $" + FINISH_GAME_MONEY);
    }

    /**
     * Simulates one game by repeatedly tossing a coin.
     * The bid doubles after each eagle and is returned when tails appears.
     *
     * @param bid the initial bet amount
     * @return the final bet amount after tails appears
     */
    private int startTheGame(int bid) {
        while (createRandomNum1or2() == EAGLE) {
            bid += bid;
        }
        return bid;
    }

    /**
     * Generates a random result representing one of two coin sides.
     *
     * @return EAGLE (1) or TAILS (2)
     */
    private int createRandomNum1or2() {
        return (int) (Math.random() * 2) + 1;
    }
}

