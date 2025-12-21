import java.util.Arrays;

public class Demo1 {
    public static void main(String[] args) {
        int[] arr = {17, 18, 5, 4, 6, 1};
        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int maxRight = -1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > maxRight) {
                    maxRight = arr[j];
                }
            }
            result[i] = maxRight;
        }

        System.out.println(Arrays.toString(result));
    }
}