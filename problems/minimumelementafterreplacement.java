import java.util.Arrays;

public class minimumelementafterreplacement {
    public static void main(String[] args) {
        int[] arr = {10, 12, 13, 14};

        int min = Integer.MAX_VALUE; // declare min outside the loop

        for (int i = 0; i < arr.length; i++) {
            int n = arr[i];
            int sum = 0;

            while (n > 0) {
                int rem = n % 10;
                sum += rem;
                n /= 10;
            }

            arr[i] = sum;            // replace element with digit sum
            min = Math.min(min, sum); // update global minimum
        }

        System.out.println("Minimum digit sum = " + min);
        System.out.println("Array after replacement = " + Arrays.toString(arr));
    }
}