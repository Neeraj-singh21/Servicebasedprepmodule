package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Question 16: Use Stream to compute the sum and average of a list of integers.
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Hirist, JavaTechOnline
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q16_SumAndAverageIntegers {

    /**
     * APPROACH 1: Traditional For-Loop Accumulator
     */
    public static void computeSumAndAverageTraditional(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Empty list!");
            return;
        }

        long sum = 0;
        for (int num : list) {
            sum += num;
        }
        double average = (double) sum / list.size();

        System.out.println("Sum: " + sum + ", Average: " + average);
    }

    /**
     * APPROACH 2A: Primitive IntStream (mapToInt)
     */
    public static void computeSumAndAveragePrimitiveStream(List<Integer> list) {
        if (list == null || list.isEmpty()) return;

        int sum = list.stream().mapToInt(Integer::intValue).sum();
        double average = list.stream().mapToInt(Integer::intValue).average().orElse(0.0);

        System.out.println("Sum: " + sum + ", Average: " + average);
    }

    /**
     * APPROACH 2B: Using IntSummaryStatistics (Single-Pass Calculation!)
     * Computes count, sum, min, average, and max all in a SINGLE traversal!
     */
    public static IntSummaryStatistics computeSummaryStatistics(List<Integer> list) {
        if (list == null) return new IntSummaryStatistics();

        return list.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();
    }

    /**
     * APPROACH 2C: Using Collectors.averagingInt() / Collectors.summingInt()
     */
    public static void computeWithCollectors(List<Integer> list) {
        if (list == null || list.isEmpty()) return;

        int sum = list.stream().collect(Collectors.summingInt(Integer::intValue));
        double avg = list.stream().collect(Collectors.averagingInt(Integer::intValue));

        System.out.println("Sum (summingInt): " + sum + ", Average (averagingInt): " + avg);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q16: Sum and Average of Integers in Stream API | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        List<Integer> numbers = Arrays.asList(10, 25, 30, 45, 50, 60, 75);
        System.out.println("Numbers: " + numbers);

        System.out.print("\n[Approach 1 - Traditional For Loop]: ");
        computeSumAndAverageTraditional(numbers);

        System.out.print("[Approach 2A - Primitive IntStream]:  ");
        computeSumAndAveragePrimitiveStream(numbers);

        System.out.print("[Approach 2C - Collectors]:           ");
        computeWithCollectors(numbers);

        System.out.println("\n[Approach 2B - IntSummaryStatistics (Single Pass)]: ");
        IntSummaryStatistics stats = computeSummaryStatistics(numbers);
        System.out.println("  Count:   " + stats.getCount());
        System.out.println("  Sum:     " + stats.getSum());
        System.out.println("  Average: " + stats.getAverage());
        System.out.println("  Min:     " + stats.getMin());
        System.out.println("  Max:     " + stats.getMax());
    }
}
