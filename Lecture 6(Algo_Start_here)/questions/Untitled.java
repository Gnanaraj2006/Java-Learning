package questions;
public class Untitled {
    public static void main(String[] args) {
        int[] arr = {12,345,2,6,7896};
        System.out.println(findNumbers(arr)); // Expected: 2
    }

    static int findNumbers(int[] arr){
        int count = 0;

        for (int index = 0; index < arr.length; index++) {
            int nums = arr[index];
            int digits = 0;

            // count digits properly
            while (nums > 0) {
                digits++;
                nums = nums / 10;
            }

            if (digits % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
