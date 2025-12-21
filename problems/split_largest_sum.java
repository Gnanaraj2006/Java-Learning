public class split_largest_sum {
    public static void main(String[] args) {

        int[] nums = {1, 4, 4};
        int k = 3;

        int result = splitArray(nums, k);
        System.out.println(result); // Output: 4
    }

    public static int splitArray(int[] nums, int k) {
        int low = 0;
        int high = 0;

        // find max element and total sum
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > low) {
                low = nums[i];
            }
            high += nums[i];
        }
        // binary search
        while (low < high) {
            int mid = low + (high - low) / 2;

            int pieces = 1;
            int currSum = 0;

            for (int i = 0; i < nums.length; i++) {
                if (currSum + nums[i] > mid) {
                    pieces++;
                    currSum = nums[i];
                } else {
                    currSum += nums[i];
                }
            }
            if (pieces > k) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
