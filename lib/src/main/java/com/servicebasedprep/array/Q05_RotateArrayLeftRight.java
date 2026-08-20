package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Question 5: Rotate an array by K positions to the left and right.
 * 
 * Company Tags: TCS, Infosys, LeetCode #189, Internshala, Wipro
 * Frequency: 7+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q05_RotateArrayLeftRight {

    /**
     * Helper in-place reverse method
     */
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    /**
     * APPROACH 1A: In-Place Reversal Algorithm (Rotate Right by K)
     * Time Complexity: O(n)
     * Space Complexity: O(1) - No extra array
     * 
     * Formula:
     * 1. Reverse entire array [0, n-1]
     * 2. Reverse first k elements [0, k-1]
     * 3. Reverse remaining n-k elements [k, n-1]
     */
    public static void rotateRightInPlace(int[] arr, int k) {
        if (arr == null || arr.length <= 1) return;
        int n = arr.length;
        k = k % n;
        if (k < 0) k += n; // handle negative k

        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    /**
     * APPROACH 1B: In-Place Reversal Algorithm (Rotate Left by K)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * 
     * Formula:
     * 1. Reverse first k elements [0, k-1]
     * 2. Reverse remaining elements [k, n-1]
     * 3. Reverse entire array [0, n-1]
     */
    public static void rotateLeftInPlace(int[] arr, int k) {
        if (arr == null || arr.length <= 1) return;
        int n = arr.length;
        k = k % n;
        if (k < 0) k += n;

        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }

    /**
     * APPROACH 2: Using Built-in Methods (Collections.rotate & System.arraycopy)
     * Collections.rotate(list, k): positive k rotates right, negative k rotates left!
     */
    public static void rotateWithCollections(Integer[] arr, int k, boolean isRight) {
        if (arr == null || arr.length <= 1) return;
        List<Integer> list = Arrays.asList(arr);
        int distance = isRight ? k : -k;
        Collections.rotate(list, distance);
    }

    public static int[] rotateWithSystemArrayCopy(int[] arr, int k, boolean isRight) {
        if (arr == null || arr.length <= 1) return arr;
        int n = arr.length;
        k = k % n;
        if (k < 0) k += n;

        int[] result = new int[n];
        if (isRight) {
            // Last k elements move to the front
            System.arraycopy(arr, n - k, result, 0, k);
            // First n-k elements move to the back
            System.arraycopy(arr, 0, result, k, n - k);
        } else {
            // First k elements move to the back
            System.arraycopy(arr, 0, result, n - k, k);
            // Remaining elements move to the front
            System.arraycopy(arr, k, result, 0, n - k);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("==================================================================");
        System.out.println(" Q05: Rotate Array Left & Right | Author: Neeraj Singh");
        System.out.println("==================================================================");

        int[] original = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        // Rotate Right In-Place
        int[] arrRight = original.clone();
        rotateRightInPlace(arrRight, k);
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("[Approach 1 - In-Place Reverse] Rotate RIGHT by " + k + ": " + Arrays.toString(arrRight));

        // Rotate Left In-Place
        int[] arrLeft = original.clone();
        rotateLeftInPlace(arrLeft, k);
        System.out.println("[Approach 1 - In-Place Reverse] Rotate LEFT by " + k + ": " + Arrays.toString(arrLeft));

        // Rotate with Collections.rotate()
        Integer[] colRight = {1, 2, 3, 4, 5, 6, 7};
        rotateWithCollections(colRight, k, true);
        System.out.println("\n[Approach 2 - Collections.rotate] Rotate RIGHT by " + k + ": " + Arrays.toString(colRight));

        // Rotate with System.arraycopy
        int[] copiedLeft = rotateWithSystemArrayCopy(original, k, false);
        System.out.println("[Approach 2 - System.arraycopy] Rotate LEFT by " + k + ": " + Arrays.toString(copiedLeft));
    }
}
