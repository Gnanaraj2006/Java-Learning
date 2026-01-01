import java.util.Arrays;

public class missingnumbercyclic {
    public static void main(String[] args) {
        int[] arr = {0,2,3,1};

        System.out.println(missingNumber(arr));
    }
        static int missingNumber(int[] nums) {
            int i = 0;

            while (i < nums.length) {
                int correct = nums[i];

                if (correct < nums.length && nums[i] != nums[correct]) {
                    // swap
                    int temp = nums[i];
                    nums[i] = nums[correct];
                    nums[correct] = temp;
                } else {
                    i++;
                }
            }

            // find missing number
            for (int index = 0; index < nums.length; index++) {
                if (nums[index] != index) {
                    return index;
                }
            }

            return nums.length;
        }
    }


