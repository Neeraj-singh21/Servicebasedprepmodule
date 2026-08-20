package com.servicebasedprep.string;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Question 5: Count the occurrences of each character in a string using HashMap and Streams.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Reddit r/javahelp, Internshala
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q05_CharFrequencyCount {

    /**
     * APPROACH 1: Using Standard HashMap (Classic Interview Loop)
     * Time Complexity: O(n)
     * Space Complexity: O(k) where k is unique characters
     */
    public static Map<Character, Integer> countCharFrequencyWithMap(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        if (str == null || str.isEmpty()) return map;

        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        return map;
    }

    /**
     * APPROACH 2: Using Java 8 Streams (Modern Functional Programming)
     * Time Complexity: O(n)
     * Space Complexity: O(k)
     */
    public static Map<Character, Long> countCharFrequencyWithStreams(String str) {
        if (str == null || str.isEmpty()) return new LinkedHashMap<>();

        return str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q05: Count Character Frequencies | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String input = "Engineering";
        System.out.println("Input String: " + input);

        System.out.println("\n[Approach 1 - LinkedHashMap with getOrDefault]:");
        Map<Character, Integer> mapRes = countCharFrequencyWithMap(input);
        mapRes.forEach((k, v) -> System.out.println("  '" + k + "' -> " + v));

        System.out.println("\n[Approach 2 - Java 8 Streams groupingBy]:");
        Map<Character, Long> streamRes = countCharFrequencyWithStreams(input);
        streamRes.forEach((k, v) -> System.out.println("  '" + k + "' -> " + v));
    }
}
