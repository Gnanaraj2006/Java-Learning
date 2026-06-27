package medium;

import java.util.*;
public class productarray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};

        System.out.println(productExceptSelf(arr));
    }

    static int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];//1 1 2 6  //
        int n = nums.length;
        Arrays.fill(ans, 1);

        int right = 1;
        int left = 1;

        for (int i = 0; i < n; i++) {

            ans[i] *= left;
            left *= nums[i];
            System.out.print(ans[i] + " ");
        }


        for (int i = n - 1; i >= 0; i--) {

            System.out.print(ans[i] + " ");

            ans[i] *= right;
            right *= nums[i];
        }

        return ans;
    }

}
