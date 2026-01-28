import java.util.*;
public class specialarray {
    public static void main(String[] args) {
        int[] nums = {0,4,3,0,4};
        System.out.println(specialArray(nums));

    }



        public static int specialArray(int[] nums) {
            Arrays.sort(nums);
            int n = nums.length;

            for (int x = 1; x <= n; x++) {
                int idx = lowerBound(nums, x);   // first index with value >= x
                int count = n - idx;             // elements >= x

                if (count == x) {
                    return x;
                }
            }
            return -1;
        }

        // Standard binary search for first index where nums[i] >= target
      public static int lowerBound(int[] nums, int target) {
            int left = 0, right = nums.length;

            while (left < right) {
                int mid = left + (right - left) / 2;

                if (nums[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            return left;
        }
    }


