package com.servicebasedprep.array;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Question 12: Count frequency of each element in an array using HashMap;
 * then find the most frequent element.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Internshala, Reddit r/javahelp
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q12_ElementFrequencyAndMostFrequent {

    public static class FrequencySummary {
        public final Map<Integer, Integer> frequencyMap;
        public final int mostFrequentElement;
        public final int maxFrequency;

        public FrequencySummary(Map<Integer, Integer> frequencyMap, int mostFrequentElement, int maxFrequency) {
            this.frequencyMap = frequencyMap;
            this.mostFrequentElement = mostFrequentElement;
            this.maxFrequency = maxFrequency;
        }

        @Override
        public String toString() {
            return "Frequencies: " + frequencyMap + "\nMost Frequent Element: " + 
                   mostFrequentElement + " (Appears " + maxFrequency + " times)";
        }
    }

    /**
     * APPROACH 1A: Count Frequency Without HashMap (Using Visited Array / Sort)
     * Time Complexity: O(n log n) with sorting, or O(n^2) without sorting
     * Space Complexity: O(1) if in-place, or O(n) for visited tracking
     */
    public static void countFrequencyWithoutMap(int[] arr) {
        if (arr == null || arr.length == 0) return;

        boolean[] visited = new boolean[arr.length];
        int mostFreqElem = arr[0];
        int maxCount = 0;

        System.out.println("Element -> Frequency (Without Map):");
        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) continue;

            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    visited[j] = true;
                    count++;
                }
            }

            System.out.println("  " + arr[i] + " -> " + count);
            if (count > maxCount) {
                maxCount = count;
                mostFreqElem = arr[i];
            }
        }
        System.out.println("Most Frequent: " + mostFreqElem + " (Count: " + maxCount + ")");
    }

    /**
     * APPROACH 1B: Using Standard HashMap (Interview Favorite)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static FrequencySummary countFrequencyWithHashMap(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new FrequencySummary(Collections.emptyMap(), 0, 0);
        }

        Map<Integer, Integer> map = new LinkedHashMap<>();
        int mostFrequent = arr[0];
        int maxFreq = 0;

        for (int num : arr) {
            int count = map.getOrDefault(num, 0) + 1;
            map.put(num, count);

            if (count > maxFreq) {
                maxFreq = count;
                mostFrequent = num;
            }
        }

        return new FrequencySummary(map, mostFrequent, maxFreq);
    }

    /**
     * APPROACH 2: Using Java 8 Streams (Collectors.groupingBy & counting)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static FrequencySummary countFrequencyWithStreams(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new FrequencySummary(Collections.emptyMap(), 0, 0);
        }

        // Group by element and count frequencies
        Map<Integer, Long> freqMapLong = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        // Find most frequent element entry
        Map.Entry<Integer, Long> maxEntry = freqMapLong.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();

        Map<Integer, Integer> freqMapInt = new LinkedHashMap<>();
        freqMapLong.forEach((k, v) -> freqMapInt.put(k, v.intValue()));

        return new FrequencySummary(freqMapInt, maxEntry.getKey(), maxEntry.getValue().intValue());
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q12: Element Frequency & Most Frequent | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] arr = {10, 20, 20, 10, 10, 20, 5, 20, 10, 30, 20};
        System.out.println("Input Array: " + Arrays.toString(arr));

        System.out.println("\n[Approach 1A - Custom Nested Loop (No Map)]:");
        countFrequencyWithoutMap(arr);

        System.out.println("\n[Approach 1B - Standard HashMap]:");
        System.out.println(countFrequencyWithHashMap(arr));

        System.out.println("\n[Approach 2 - Java 8 Streams groupingBy]:");
        System.out.println(countFrequencyWithStreams(arr));
    }
}
