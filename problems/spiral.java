import java.util.Arrays;

public class spiral {
    public static void main(String[] args) {
        // Since we put the method inside the same class, we can call it directly
        int n = 3;

        // Generate the spiral matrix
        int[][] result = generateMatrix(n);

        // Print the result to the console
        System.out.println("Generated Spiral Matrix for n = " + n + ":");
        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }

    // Keeping it static allows main to call it directly without creating an object
    public static int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];

        // Define our 4 boundaries
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;

        int num = 1; // The counter to fill the matrix

        while (num <= n * n) {
            // 1. Move from left to right along the top row
            for (int i = left; i <= right; i++) {
                matrix[top][i] = num++;
            }
            top++; // Move the top boundary down

            // 2. Move from top to bottom along the right column
            for (int i = top; i <= bottom; i++) {
                matrix[i][right] = num++;
            }
            right--; // Move the right boundary left

            // 3. Move from right to left along the bottom row
            for (int i = right; i >= left; i--) {
                matrix[bottom][i] = num++;
            }
            bottom--; // Move the bottom boundary up

            // 4. Move from bottom to top along the left column
            for (int i = bottom; i >= top; i--) {
                matrix[i][left] = num++;
            }
            left++; // Move the left boundary right
        }

        return matrix;
    }
}