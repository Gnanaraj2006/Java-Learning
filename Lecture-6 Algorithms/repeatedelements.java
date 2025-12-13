import java.util.*;
public class repeatedelements {
    public static void main(String[] args) {
        int[] arr = {3,7,3,1,6,1};
        int[] ans = removetheserepeated(arr);
        System.out.println(Arrays.toString(ans));
    }
    static int[] removetheserepeated(int[] arr){
        int[] result = new int[2];
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            int val = Math.abs(arr[i]);

            if (arr[val - 1] < 0) {
                result[index++] = val;
            } else {
                arr[val - 1] = -arr[val - 1];
            }
        }
        return result;
    }
    }

