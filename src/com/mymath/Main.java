/**
 * Java program to demonstrate BigInteger.mod(BigInteger big) with negative parameter.
 */

package com.mymath;

import java.math.BigInteger;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating two BigInteger one of which is less than zero
        BigInteger big = new BigInteger("12");
        BigInteger big1 = new BigInteger("-13");

        // Calling method mod()
        big.mod(big1); // Output: java.lang.ArithmeticException because method mod() works only with positive numbers

    }
}