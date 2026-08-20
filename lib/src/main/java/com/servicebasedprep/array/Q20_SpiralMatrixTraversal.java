package com.servicebasedprep.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Question 20: Given a 2D matrix, print it in spiral order (LeetCode #54).
 * 
 * Company Tags: TCS Digital, Infosys SP, Cognizant, Wipro, LeetCode #54, GitHub
 * Frequency: 4+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q20_SpiralMatrixTraversal {

    /**
     * APPROACH 1: 4-Boundary Pointers (Optimal Standard Solution)
     * Time Complexity: O(m * n) - Visits each matrix cell exactly once
     * Space Complexity: O(1) auxiliary space (excluding the output list)
     * 
     * Logic:
     * - Maintain 4 boundaries: top, bottom, left, right.
     * - Step 1: Traverse left -> right along 'top' boundary, then top++.
     * - Step 2: Traverse top -> bottom along 'right' boundary, then right--.
     * - Step 3: (If top <= bottom) Traverse right -> left along 'bottom' boundary, then bottom--.
     * - Step 4: (If left <= right) Traverse bottom -> top along 'left' boundary, then left++.
     * - Repeat until top > bottom or left > right.
     */
    public static List<Integer> spiralOrderBoundaries(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return result;
        }

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // 1. Move Right: along the 'top' row
            for (int col = left; col <= right; col++) {
                result.add(matrix[top][col]);
            }
            top++;

            // 2. Move Down: along the 'right' column
            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;

            // 3. Move Left: along the 'bottom' row (check condition if rows still remain)
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result.add(matrix[bottom][col]);
                }
                bottom--;
            }

            // 4. Move Up: along the 'left' column (check condition if cols still remain)
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }

        return result;
    }

    /**
     * APPROACH 2: Direction Vectors Simulation
     * Time Complexity: O(m * n)
     * Space Complexity: O(m * n) for visited matrix
     * 
     * Directions: 0 = Right, 1 = Down, 2 = Left, 3 = Up
     */
    public static List<Integer> spiralOrderSimulation(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return result;

        int m = matrix.length;
        int n = matrix[0].length;
        boolean[][] visited = new boolean[m][n];

        // Direction offsets: Right -> Down -> Left -> Up
        int[] dRow = {0, 1, 0, -1};
        int[] dCol = {1, 0, -1, 0};

        int r = 0, c = 0, dir = 0;

        for (int i = 0; i < m * n; i++) {
            result.add(matrix[r][c]);
            visited[r][c] = true;

            int nextR = r + dRow[dir];
            int nextC = c + dCol[dir];

            // Check if next cell is within bounds and not visited
            if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n && !visited[nextR][nextC]) {
                r = nextR;
                c = nextC;
            } else {
                // Change direction clockwise
                dir = (dir + 1) % 4;
                r += dRow[dir];
                c += dCol[dir];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q20: Spiral Matrix Traversal | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        int[][] matrix = {
            { 1,  2,  3,  4},
            { 5,  6,  7,  8},
            { 9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        System.out.println("Input 4x4 Matrix:");
        for (int[] row : matrix) {
            System.out.println("  " + Arrays.toString(row));
        }

        List<Integer> spiral1 = spiralOrderBoundaries(matrix);
        System.out.println("\n[Approach 1 - 4-Boundary Loop O(1) aux space]:");
        System.out.println("Spiral Order: " + spiral1);

        List<Integer> spiral2 = spiralOrderSimulation(matrix);
        System.out.println("\n[Approach 2 - Direction Vectors Simulation]:");
        System.out.println("Spiral Order: " + spiral2);

        // Non-square test case (3x4)
        int[][] matrix2 = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        System.out.println("\nNon-Square 3x4 Matrix Spiral: " + spiralOrderBoundaries(matrix2));
    }
}
