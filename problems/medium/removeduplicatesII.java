package medium;

import java.util.Arrays;

public class removeduplicatesII {

    public static void main(String[] args) {
        int[] arr = {1,1,1,2,2,3};
        System.out.println(Arrays.toString(duplicates(arr)));
    }


//
//    1,1,2,2,3
//            j

    static int[] duplicates(int[] nums) {
//1,1,2,2,3,_
        if (nums.length <= 2) {
            return nums;
        }

        int k = 2;

        for (int i = 2; i < nums.length; i++) {
            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }

        return nums;
        }

}
