package com.servicebasedprep.string;

import java.util.stream.Collectors;

/**
 * Question 17: Remove all whitespaces from a string without using replaceAll().
 * 
 * Company Tags: TCS Ninja, Infosys, Wipro, Cognizant, W3Schools
 * Frequency: 4+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q17_RemoveAllWhitespaces {

    /**
     * APPROACH 1A: Char Array In-Place Filter (Custom / No Built-In)
     * Time Complexity: O(n)
     * Space Complexity: O(n) for char array
     */
    public static String removeWhitespacesCharArray(String str) {
        if (str == null) return null;

        char[] chars = str.toCharArray();
        int writeIdx = 0;

        for (int i = 0; i < chars.length; i++) {
            // Check if char is not space, tab, newline, or carriage return
            if (chars[i] != ' ' && chars[i] != '\t' && chars[i] != '\n' && chars[i] != '\r') {
                chars[writeIdx++] = chars[i];
            }
        }

        return new String(chars, 0, writeIdx);
    }

    /**
     * APPROACH 1B: Using StringBuilder with Character.isWhitespace()
     */
    public static String removeWhitespacesStringBuilder(String str) {
        if (str == null) return null;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (!Character.isWhitespace(c)) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * APPROACH 2: Using Java 8 Streams
     */
    public static String removeWhitespacesStream(String str) {
        if (str == null) return null;

        return str.chars()
                .filter(c -> !Character.isWhitespace(c))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q17: Remove All Whitespaces (No replaceAll) | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testCases = {
            "  Java   Spring   Boot  ",
            "T C S   D i g i t a l",
            "Hello\tWorld\n2026\r\n!"
        };

        for (String test : testCases) {
            System.out.println("Input: \"" + test + "\"");
            System.out.println("  [Approach 1A - Char Array]:    \"" + removeWhitespacesCharArray(test) + "\"");
            System.out.println("  [Approach 1B - StringBuilder]: \"" + removeWhitespacesStringBuilder(test) + "\"");
            System.out.println("  [Approach 2  - Streams]:       \"" + removeWhitespacesStream(test) + "\"");
            System.out.println();
        }
    }
}
