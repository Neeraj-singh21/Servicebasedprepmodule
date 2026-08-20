package com.servicebasedprep.string;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Question 7: Reverse words in a sentence (LeetCode #151).
 * Example: "  the sky   is blue  " -> "blue is sky the"
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, LeetCode #151, Glassdoor
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q07_ReverseWordsInSentence {

    /**
     * APPROACH 1: Custom In-Place Algorithm (Two-Pointer Word Reverse)
     * Time Complexity: O(n)
     * Space Complexity: O(n) for char array manipulation
     * 
     * Logic:
     * 1. Clean extra spaces (leading, trailing, multiple spaces in between).
     * 2. Reverse the entire character array.
     * 3. Reverse each individual word within the reversed sentence.
     */
    public static String reverseWordsInPlace(String s) {
        if (s == null) return null;

        char[] a = s.toCharArray();
        int n = a.length;

        // Step 1: Clean multiple spaces into standard format
        int i = 0, j = 0;
        while (j < n) {
            while (j < n && a[j] == ' ') j++; // skip spaces
            while (j < n && a[j] != ' ') a[i++] = a[j++]; // copy word
            while (j < n && a[j] == ' ') j++; // skip spaces
            if (j < n) a[i++] = ' '; // add single space between words
        }
        int len = i; // length of trimmed character sequence

        // Step 2: Reverse entire cleaned character sequence
        reverse(a, 0, len - 1);

        // Step 3: Reverse each word individually
        int start = 0;
        for (int end = 0; end <= len; end++) {
            if (end == len || a[end] == ' ') {
                reverse(a, start, end - 1);
                start = end + 1;
            }
        }

        return new String(a, 0, len);
    }

    private static void reverse(char[] a, int start, int end) {
        while (start < end) {
            char temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++;
            end--;
        }
    }

    /**
     * APPROACH 2: Using Built-in Regex Split & Collections.reverse()
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static String reverseWordsWithSplit(String s) {
        if (s == null) return null;

        // Split by 1 or more whitespace characters
        String[] words = s.trim().split("\\s+");
        List<String> wordList = Arrays.asList(words);
        Collections.reverse(wordList);

        return String.join(" ", wordList);
    }

    /**
     * APPROACH 3: Using Java 8 Streams
     */
    public static String reverseWordsStream(String s) {
        if (s == null) return null;

        String[] words = s.trim().split("\\s+");
        return Arrays.stream(words)
                .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                    Collections.reverse(list);
                    return String.join(" ", list);
                }));
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q07: Reverse Words in a Sentence | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] sentences = {
            "the sky is blue",
            "  hello world  ",
            "a good   example",
            "SingleWord"
        };

        for (String test : sentences) {
            String res1 = reverseWordsInPlace(test);
            String res2 = reverseWordsWithSplit(test);
            System.out.println("Input:  \"" + test + "\"");
            System.out.println("  [Approach 1 - Custom In-Place Algorithm]: \"" + res1 + "\"");
            System.out.println("  [Approach 2 - Regex Split & Collections]: \"" + res2 + "\"");
            System.out.println();
        }
    }
}
