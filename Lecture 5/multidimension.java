import java.util.Arrays;
import java.util.Scanner;

public class multidimension {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Indirect declaration with size
        int[][] arr = new int[3][2];

        // Direct initialization
        int[][] arr2d = {
            {1, 2, 3, 4},
            {5, 6, 7},
            {23, 44, 5, 6}
        };

        // Properly print 2D array
        System.out.println("arr2d: " + Arrays.deepToString(arr2d));

        // Input elements into arr
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Enter element for arr[" + i + "][" + j + "]: ");
                arr[i][j] = in.nextInt();
            }
        }

        // Print arr after input
        System.out.println("arr: " + Arrays.deepToString(arr));
    }
}
