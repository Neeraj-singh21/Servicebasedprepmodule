package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * Question 16: Find the product of all array elements except itself — without division.
 * 
 * Company Tags: TCS Digital, Infosys SP, Cognizant Elevate, LeetCode #238
 * Frequency: 5+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q16_ProductExceptSelf {

    /**
     * APPROACH 1: Prefix & Suffix Products (Optimal O(n) Time, O(1) Auxiliary Space)
     * Time Complexity: O(n) - Two passes
     * Space Complexity: O(1) auxiliary space (excluding the output array)
     * 
     * Logic:
     * - The product of all elements except arr[i] = (Product of all elements to left of i) * (Product of all elements to right of i).
     * - Pass 1 (Left to Right): Store prefix product in result array.
     * - Pass 2 (Right to Left): Multiply with running suffix product on the fly.
     * - Zero division is completely avoided!
     */
    public static int[] productExceptSelfInPlace(int[] nums) {
        if (nums == null || nums.length == 0) return new int[0];
        int n = nums.length;
        int[] result = new int[n];

        // Step 1: Left prefix product
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        // Step 2: Right suffix product on the fly
        int rightSuffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * rightSuffix;
            rightSuffix *= nums[i];
        }

        return result;
    }

    /**
     * APPROACH 2: Two-Array Prefix & Suffix Table (Classic DP Style)
     * Time Complexity: O(n)
     * Space Complexity: O(n) for prefix and suffix arrays
     */
    public static int[] productExceptSelfWithArrays(int[] nums) {
        if (nums == null || nums.length == 0) return new int[0];
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];
        int[] result = new int[n];

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = left[i - 1] * nums[i - 1];
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            result[i] = left[i] * right[i];
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q16: Product of Array Except Self | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[] test1 = {1, 2, 3, 4};             // -> [24, 12, 8, 6]
        int[] test2 = {-1, 1, 0, -3, 3};         // -> [0, 0, 9, 0, 0] (Handling 0s!)

        System.out.println("Input 1: " + Arrays.toString(test1));
        System.out.println("[Approach 1 - Prefix/Suffix O(1) aux space]: " + 
                Arrays.toString(productExceptSelfInPlace(test1)));
        System.out.println("[Approach 2 - Explicit Prefix/Suffix arrays]:   " + 
                Arrays.toString(productExceptSelfWithArrays(test1)));

        System.out.println("\nInput 2 (Contains Zero): " + Arrays.toString(test2));
        System.out.println("[Approach 1 - Handles Zero Seamlessly]:       " + 
                Arrays.toString(productExceptSelfInPlace(test2)));
    }
}
