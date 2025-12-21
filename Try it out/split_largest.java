import java.util.Arrays;

public class split_largest {
    public static void main(String[] args) {
        
        int[] arr = {7,2,5,10,8};
        Arrays.sort(arr);
        int k = 2;
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }
        System.out.println(sum);
    }
}
