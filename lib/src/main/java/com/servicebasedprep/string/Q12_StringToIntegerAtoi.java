package com.servicebasedprep.string;

/**
 * Question 12: Convert a string to integer without using parseInt() — handle negatives & overflow (LeetCode #8 Atoi).
 * 
 * Company Tags: TCS Digital, Infosys DSE, Wipro, Cognizant, LeetCode #8
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q12_StringToIntegerAtoi {

    /**
     * APPROACH 1: Custom Algorithmic Conversion (LeetCode #8 Standard)
     * Time Complexity: O(n) - Single pass
     * Space Complexity: O(1) - Zero extra memory
     * 
     * Handles:
     * 1. Leading whitespaces (e.g. "   -42")
     * 2. Optional '+' or '-' sign
     * 3. Reading digits until first non-digit character (e.g. "4193 with words" -> 4193)
     * 4. 32-bit Integer Overflow clamping (Integer.MAX_VALUE = 2147483647, Integer.MIN_VALUE = -2147483648)
     */
    public static int myAtoi(String s) {
        if (s == null || s.isEmpty()) return 0;

        int i = 0;
        int n = s.length();

        // 1. Skip leading whitespaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        if (i == n) return 0;

        // 2. Check for optional '+' or '-' sign
        int sign = 1;
        if (s.charAt(i) == '+') {
            i++;
        } else if (s.charAt(i) == '-') {
            sign = -1;
            i++;
        }

        // 3. Convert digits and guard against 32-bit overflow
        long total = 0; // Using long for overflow detection before clamping

        while (i < n) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                break; // Stop at first non-digit
            }

            int digit = c - '0';
            total = total * 10 + digit;

            // Check overflow
            if (sign == 1 && total > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign == -1 && (-total) < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }

            i++;
        }

        return (int) (sign * total);
    }

    /**
     * APPROACH 2: Using Built-in Integer.parseInt() (Standard Java API)
     */
    public static int parseWithBuiltIn(String s) {
        if (s == null) return 0;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            System.out.println("  [Built-in Error]: Invalid format or overflow for \"" + s + "\"");
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q12: String to Integer (Custom Atoi) | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testCases = {
            "42",
            "   -42",
            "4193 with words",
            "words and 987",
            "-91283472332", // Overflow beyond MIN_VALUE
            "+2147483648",  // Overflow beyond MAX_VALUE
            "00000-42a1234"
        };

        for (String test : testCases) {
            int customRes = myAtoi(test);
            System.out.printf("Input: \"%-20s\" -> [Custom Atoi O(1) space]: %d%n", test, customRes);
        }
    }
}
