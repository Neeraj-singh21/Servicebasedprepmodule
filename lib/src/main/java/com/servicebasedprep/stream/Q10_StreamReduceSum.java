package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Question 10: Explain reduce() in Stream API with a code example (sum of elements).
 * 
 * Company Tags: TCS, Infosys, Wipro, Cognizant, Medium, Codefinity
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q10_StreamReduceSum {

    public static void demonstrateReduceForms() {
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25);
        System.out.println("Input Numbers: " + numbers);

        // FORM 1: T reduce(T identity, BinaryOperator<T> accumulator)
        // 'identity' is the initial value (0 for sum, 1 for product)
        int sumWithIdentity = numbers.stream()
                .reduce(0, (a, b) -> a + b); // or Integer::sum
        System.out.println("Form 1 (with identity 0) -> Sum: " + sumWithIdentity);

        // FORM 2: Optional<T> reduce(BinaryOperator<T> accumulator)
        // No identity provided -> Returns Optional to handle empty stream safely
        Optional<Integer> sumOptional = numbers.stream()
                .reduce(Integer::sum);
        System.out.println("Form 2 (no identity) -> Optional Sum: " + sumOptional.orElse(0));

        // Form 2 with empty list
        List<Integer> emptyList = Arrays.asList();
        Optional<Integer> emptySum = emptyList.stream().reduce(Integer::sum);
        System.out.println("Form 2 with Empty List: " + emptySum);

        // FORM 3: Three-argument reduce (Used in Parallel Streams with Combiner)
        // <U> U reduce(U identity, BiFunction<U, ? super T, U> accumulator, BinaryOperator<U> combiner)
        int parallelSum = numbers.parallelStream()
                .reduce(0,
                        (subtotal, element) -> subtotal + element, // accumulator
                        Integer::sum);                             // combiner for merging parallel thread results
        System.out.println("Form 3 (Parallel Stream with Combiner) -> Sum: " + parallelSum);
    }

    /**
     * Traditional For-Loop Accumulator Comparison
     */
    public static int sumTraditional(List<Integer> list) {
        if (list == null) return 0;
        int total = 0;
        for (int num : list) {
            total += num;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q10: Stream reduce() Deep Dive | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        demonstrateReduceForms();

        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println("\n[Approach 1 - Traditional For Loop Accumulator]: " + sumTraditional(nums));
        System.out.println("[Approach 2 - Stream reduce(0, Integer::sum)]:      " + nums.stream().reduce(0, Integer::sum));
    }
}
