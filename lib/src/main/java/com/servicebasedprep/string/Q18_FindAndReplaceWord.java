package com.servicebasedprep.string;

/**
 * Question 18: Find and replace a word in a string without using replaceAll().
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Reddit r/javahelp, GitHub
 * Frequency: 4+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q18_FindAndReplaceWord {

    /**
     * APPROACH 1: Custom Algorithmic Replacement (Using indexOf & StringBuilder)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     * 
     * Logic:
     * - Find index of 'target' using s.indexOf(target, startIndex).
     * - If found, append text up to target, append 'replacement', move index by target.length().
     * - Repeat until no more occurrences exist; then append remainder of string.
     */
    public static String replaceWordCustom(String str, String target, String replacement) {
        if (str == null || target == null || replacement == null || target.isEmpty()) {
            return str;
        }

        StringBuilder sb = new StringBuilder();
        int i = 0;
        int targetLen = target.length();

        while (i < str.length()) {
            int matchIdx = str.indexOf(target, i);

            if (matchIdx == -1) {
                // No more matches, append remaining string
                sb.append(str.substring(i));
                break;
            }

            // Append characters before the match
            sb.append(str, i, matchIdx);
            // Append replacement word
            sb.append(replacement);
            // Jump pointer past the matched target
            i = matchIdx + targetLen;
        }

        return sb.toString();
    }

    /**
     * APPROACH 2: Using Built-in String.replace()
     */
    public static String replaceWordBuiltIn(String str, String target, String replacement) {
        if (str == null || target == null || replacement == null) return str;
        return str.replace(target, replacement);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q18: Find & Replace Word (Without replaceAll) | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String sentence = "Java is awesome and Java is fast. I love Java!";
        String target = "Java";
        String replacement = "Python";

        System.out.println("Original:    \"" + sentence + "\"");
        System.out.println("Target:      \"" + target + "\"");
        System.out.println("Replacement: \"" + replacement + "\"");

        String res1 = replaceWordCustom(sentence, target, replacement);
        String res2 = replaceWordBuiltIn(sentence, target, replacement);

        System.out.println("\n[Approach 1 - Custom Index Scan & StringBuilder]:\n  \"" + res1 + "\"");
        System.out.println("[Approach 2 - String.replace()]:\n  \"" + res2 + "\"");
    }
}
