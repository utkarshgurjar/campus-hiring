package com.campus.hiring.util;

import com.campus.hiring.exception.InvalidInputException;
import java.math.BigInteger;
import java.util.List;

public final class InputProcessorUtil {

    private InputProcessorUtil() {
        // Prevents instantiation of utility class
    }

    /**
     * Checks if a string represents an integer (positive, negative, or zero).
     */
    public static boolean isNumber(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^-?\\d+$");
    }

    /**
     * Checks if a string contains only alphabetic characters.
     */
    public static boolean isAlphabet(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z]+$");
    }

    /**
     * Checks if a number (represented as a BigInteger string) is even.
     */
    public static boolean isEven(String numStr) {
        try {
            BigInteger num = new BigInteger(numStr);
            return num.mod(BigInteger.valueOf(2)).equals(BigInteger.ZERO);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Failed to parse number for even/odd check: " + numStr);
        }
    }

    /**
     * Sums all numbers in the list using BigInteger to prevent overflow.
     */
    public static String sumNumbers(List<String> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return "0";
        }
        BigInteger total = BigInteger.ZERO;
        for (String numStr : numbers) {
            total = total.add(new BigInteger(numStr));
        }
        return total.toString();
    }

    /**
     * Builds the reversed, alternating-cased concatenation string from alphabetical elements.
     */
    public static String buildConcatString(List<String> alphabets) {
        if (alphabets == null || alphabets.isEmpty()) {
            return "";
        }
        StringBuilder combined = new StringBuilder();
        for (String s : alphabets) {
            combined.append(s);
        }
        String reversed = combined.reverse().toString();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        return result.toString();
    }
}
