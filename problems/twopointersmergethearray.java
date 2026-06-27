import java.lang.reflect.Array;
import java.util.Arrays;

public class twopointersmergethearray {

    public static void main(String[] args) {

        int[] arr = {1,2,3,4};
                int[] arr1 = {5,6,7,8};
        System.out.println(Arrays.toString(merge(arr,arr1)));
    }

    static int[] merge(int[] arr, int[] arr1) {
        int[] mix = new int[arr.length + arr1.length];
        int m = arr.length - 1;
        int n = arr.length - 1;
       int i=0;
       int j =0;


        int k = 0;

//1 2 3 4
        // 5 6 7 8
        for (int e = 0; e < mix.length; e++) {
            if (i < mix.length && j < mix.length) {
                if (arr[i] < arr1[j]) {
                    mix[k] = arr[i];
                    i++;
                } else if (arr[i] > arr1[j]) {
                    mix[k] = arr1[j];
                    j++;
                }
k++;
            }
        }
   return mix; }
}
