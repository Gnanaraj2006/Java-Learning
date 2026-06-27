public class subarrayofvar {
    public static void main(String[] args) {
        int[] arr = {2,3,1};
        System.out.println(sum(arr));
    }

    static int sum(int[] nums) {


        int[] arr = new int[nums.length];
        arr[0] = nums[0];
        int max = 0;
        for (int i = 1; i < nums.length; i++) {
            int sum = nums[i - 1] + nums[i];
            max = Math.max(sum, nums[i]);

            if (nums[i] == arr[i - 1]) {
                arr[i] = nums[i] + arr[i - 1];
            } else {
                arr[i] = max;
            }
        }
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }
        return total;
    }
}
