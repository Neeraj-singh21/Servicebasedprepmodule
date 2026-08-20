package com.servicebasedprep.string;

/**
 * Question 8: Check if a string contains only digits / only alphabets / is alphanumeric.
 * 
 * Company Tags: TCS Ninja, Infosys, Wipro, Cognizant, Glassdoor, Reddit r/javahelp
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q08_CheckDigitsAlphabetsAlphanumeric {

    public enum StringType {
        ONLY_DIGITS,
        ONLY_ALPHABETS,
        ALPHANUMERIC,
        SPECIAL_OR_EMPTY
    }

    /**
     * APPROACH 1: Pure ASCII Range Checks (No Regex / Highest Performance)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static boolean isOnlyDigitsManual(String s) {
        if (s == null || s.isEmpty()) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }

    public static boolean isOnlyAlphabetsManual(String s) {
        if (s == null || s.isEmpty()) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'))) return false;
        }
        return true;
    }

    public static boolean isAlphanumericManual(String s) {
        if (s == null || s.isEmpty()) return false;
        boolean hasLetter = false;
        boolean hasDigit = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean isDigit = (c >= '0' && c <= '9');
            boolean isLetter = ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'));

            if (!isDigit && !isLetter) return false;
            if (isDigit) hasDigit = true;
            if (isLetter) hasLetter = true;
        }
        return hasLetter && hasDigit; // Strictly contains both letter and digit
    }

    /**
     * APPROACH 2: Using Built-in Regex & Character API
     * Time Complexity: O(n)
     */
    public static boolean isOnlyDigitsRegex(String s) {
        return s != null && s.matches("\\d+");
    }

    public static boolean isOnlyAlphabetsRegex(String s) {
        return s != null && s.matches("[a-zA-Z]+");
    }

    public static boolean isAlphanumericRegex(String s) {
        return s != null && s.matches("^(?=.*[a-zA-Z])(?=.*[0-9])[a-zA-Z0-9]+$");
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q08: Check Digits / Alphabets / Alphanumeric | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testStrings = {
            "123456",
            "HelloWorld",
            "TCS2026Digital",
            "Java_123",
            "123.45",
            ""
        };

        for (String test : testStrings) {
            System.out.println("Testing: \"" + test + "\"");
            System.out.println("  Digits Only:    Manual = " + isOnlyDigitsManual(test) + ", Regex = " + isOnlyDigitsRegex(test));
            System.out.println("  Alphabets Only: Manual = " + isOnlyAlphabetsManual(test) + ", Regex = " + isOnlyAlphabetsRegex(test));
            System.out.println("  Alphanumeric:   Manual = " + isAlphanumericManual(test) + ", Regex = " + isAlphanumericRegex(test));
            System.out.println();
        }
    }
}
