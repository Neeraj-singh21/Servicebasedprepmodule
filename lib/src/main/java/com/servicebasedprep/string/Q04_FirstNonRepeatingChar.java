package com.servicebasedprep.string;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Question 4: Find the first non-repeating character in a string (LeetCode #387).
 * 
 * Company Tags: TCS Ninja/Digital, Infosys, Wipro, Cognizant, LeetCode #387
 * Frequency: 8+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q04_FirstNonRepeatingChar {

    /**
     * APPROACH 1: 2-Pass ASCII Frequency Array (Optimal O(n) Time, O(1) Space)
     * Time Complexity: O(n) - Two linear scans
     * Space Complexity: O(1) - Fixed 256 size array
     * 
     * Pass 1: Count frequency of each character.
     * Pass 2: Traverse original string again to find the FIRST character with frequency == 1.
     */
    public static Character findFirstNonRepeatingChar(String s) {
        if (s == null || s.isEmpty()) return null;

        int[] freq = new int[256];

        // Pass 1: Build frequency table
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        // Pass 2: Find first character with count 1
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                return s.charAt(i);
            }
        }

        return null; // No non-repeating character exists
    }

    /**
     * APPROACH 2: Using LinkedHashMap (Preserves Insertion Order)
     * Time Complexity: O(n)
     * Space Complexity: O(k) where k is distinct characters
     */
    public static Character findFirstNonRepeatingWithMap(String s) {
        if (s == null || s.isEmpty()) return null;

        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return null;
    }

    /**
     * APPROACH 3: Java 8 Streams
     */
    public static Character findFirstNonRepeatingStream(String s) {
        if (s == null || s.isEmpty()) return null;

        return s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1L)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q04: First Non-Repeating Character | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testStrings = {
            "swiss",        // 'w'
            "leetcode",     // 'l'
            "loveleetcode", // 'v'
            "aabbcc",       // null
            "geeksforgeeks" // 'f'
        };

        for (String test : testStrings) {
            Character res1 = findFirstNonRepeatingChar(test);
            Character res2 = findFirstNonRepeatingWithMap(test);
            Character res3 = findFirstNonRepeatingStream(test);

            System.out.printf("Input: \"%-14s\" -> [Freq Array]: %-4s | [LinkedHashMap]: %-4s | [Stream]: %s%n",
                    test, res1 != null ? res1 : "None", res2 != null ? res2 : "None", res3 != null ? res3 : "None");
        }
    }
}
