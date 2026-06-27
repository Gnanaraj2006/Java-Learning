import java.util.*;

class exceptitself{

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        // Initialize result array
        Arrays.fill(res, 1);

        // Left products (prefix)
        int left = 1;
        for (int i = 0; i < n; i++) {
            res[i] = left;
            left *= nums[i];
        }

        // Right products (suffix)
        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            res[i] *= right;
            right *= nums[i];
        }

        return res;
    }

    // Main function
    public static void main(String[] args) {
        exceptitself sol = new exceptitself();

        // Example input
        int[] nums = {1, 2, 3, 4};

        int[] result = sol.productExceptSelf(nums);

        // Print output
        System.out.println("Output:");
        for (int val : result) {
            System.out.print(val + " ");
        }
    }
}