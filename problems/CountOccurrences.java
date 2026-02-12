import java.util.Arrays;

public class CountOccurrences {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2,  2, 4};    // Example array
        System.out.println(count(arr));
    }
    static int count(int[] arr){
        int count = 1;
        Arrays.sort(arr);

        for (int i = 1; i < arr.length; i++) {
            if(arr[i]==arr[i-1]){
                count++;
            }
        }

    return count; }
}