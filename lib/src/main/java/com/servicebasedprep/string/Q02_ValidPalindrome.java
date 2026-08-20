package com.servicebasedprep.string;

/**
 * Question 2: Check if a String is a palindrome — handle case-insensitivity and spaces (LeetCode #125).
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, LeetCode #125, Reddit r/javahelp
 * Frequency: 9+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q02_ValidPalindrome {

    /**
     * APPROACH 1: Two-Pointer Technique (Optimal O(n) Time, O(1) Auxiliary Space)
     * Time Complexity: O(n) - Single pass
     * Space Complexity: O(1) - Zero extra string/array allocations
     * 
     * Logic:
     * - 'left' pointer at 0, 'right' pointer at length - 1.
     * - Skip characters that are not alphanumeric.
     * - Compare characters case-insensitively.
     * - If mismatch found -> return false.
     * - If left >= right -> return true.
     */
    public static boolean isPalindromeTwoPointer(String s) {
        if (s == null) return false;
        if (s.length() <= 1) return true;

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Move left pointer past non-alphanumeric characters
            while (left < right && !isAlphaNumeric(s.charAt(left))) {
                left++;
            }
            // Move right pointer past non-alphanumeric characters
            while (left < right && !isAlphaNumeric(s.charAt(right))) {
                right--;
            }

            char cLeft = toLower(s.charAt(left));
            char cRight = toLower(s.charAt(right));

            if (cLeft != cRight) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    private static boolean isAlphaNumeric(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }

    private static char toLower(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (char) (c + 32); // ASCII difference between upper and lower case is 32
        }
        return c;
    }

    /**
     * APPROACH 2: Using Built-in Regex & StringBuilder
     * Time Complexity: O(n)
     * Space Complexity: O(n) for filtered string allocation
     */
    public static boolean isPalindromeWithRegex(String s) {
        if (s == null) return false;

        // Clean string: keep only letters and digits, convert to lowercase
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reversed = new StringBuilder(cleaned).reverse().toString();

        return cleaned.equals(reversed);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q02: Valid Palindrome (Case & Space Insensitive) | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testCases = {
            "A man, a plan, a canal: Panama", // true
            "race a car",                     // false
            "Was it a car or a cat I saw?",   // true
            "No 'x' in Nixon",                // true
            " ",                              // true
            "0P"                              // false
        };

        for (String test : testCases) {
            boolean res1 = isPalindromeTwoPointer(test);
            boolean res2 = isPalindromeWithRegex(test);
            System.out.printf("Input: \"%-32s\" -> [Two-Pointer O(1) space]: %-5b | [Regex/Builder]: %b%n",
                    test, res1, res2);
        }
    }
}
