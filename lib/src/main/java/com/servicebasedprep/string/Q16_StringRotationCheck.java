package com.servicebasedprep.string;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Question 16: Check if a string is a rotation of another string.
 * Example: "ABCD" and "CDAB" are rotations of each other.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, LeetCode Discuss, GeeksforGeeks
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q16_StringRotationCheck {

    /**
     * APPROACH 1: Concatenation Trick (Most Famous & Optimal O(n) Solution)
     * Time Complexity: O(n)
     * Space Complexity: O(n) for (s1 + s1)
     * 
     * Logic:
     * - If s1 and s2 have different lengths, return false.
     * - In (s1 + s1), all possible rotations of s1 are present as substrings!
     * - Example: s1 = "ABCD" -> s1 + s1 = "ABCDABCD"
     *   Rotations: "BCDA", "CDAB", "DABC", "ABCD" -> all are substrings of "ABCDABCD".
     */
    public static boolean isRotationConcatenation(String s1, String s2) {
        if (s1 == null || s2 == null) return false;
        if (s1.length() != s2.length()) return false;

        String combined = s1 + s1;
        return combined.contains(s2);
    }

    /**
     * APPROACH 2: Queue / Character Shift Simulation (Without (s1 + s1))
     * Time Complexity: O(n^2)
     * Space Complexity: O(n)
     */
    public static boolean isRotationQueueSimulation(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) return false;

        Queue<Character> q1 = new LinkedList<>();
        Queue<Character> q2 = new LinkedList<>();

        for (char c : s1.toCharArray()) q1.add(c);
        for (char c : s2.toCharArray()) q2.add(c);

        int k = s2.length();
        while (k > 0) {
            char head = q2.remove();
            q2.add(head); // rotate q2 by 1 position

            if (q1.equals(q2)) {
                return true;
            }
            k--;
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q16: Check String Rotation | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[][] testCases = {
            {"ABCD", "CDAB"},
            {"ABCD", "ACBD"},
            {"waterbottle", "erbottlewat"},
            {"hello", "llohe"},
            {"abc", "abcd"}
        };

        for (String[] pair : testCases) {
            String s1 = pair[0];
            String s2 = pair[1];
            boolean res1 = isRotationConcatenation(s1, s2);
            boolean res2 = isRotationQueueSimulation(s1, s2);

            System.out.printf("\"%s\" & \"%-12s\" -> [Concatenation Trick]: %-5b | [Queue Simulation]: %b%n",
                    s1, s2, res1, res2);
        }
    }
}
