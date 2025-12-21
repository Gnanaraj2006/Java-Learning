public class findtheduplicate {

    public static void main(String[] args) {
        int[] nums = {1, 3, 4, 2, 2};


        System.out.println(findDuplicate(nums));
    }

    static int findDuplicate(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]);   //get actual value

            if (nums[val - 1] < 0) {       //already visited
                return val;
            }
//time complexity is O(n)
            //space complexity O(1)
       nums[val - 1] = -nums[val - 1];
        }
        return -1;
    }
}
