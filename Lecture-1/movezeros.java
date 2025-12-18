import java.util.Arrays;

public class movezeros{
    public static void main(String[] args) {
        int[] arr = {1, 2, 0, 4, 3, 0, 5, 0};
        int result = twopointer(arr);
        System.out.println(Arrays.toString(arr));

    }
    static int twopointer(int[] arr){
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        return 0;

    }
}