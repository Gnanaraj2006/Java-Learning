public class PivotIndexProblem {

    public static void main(String[] args) {
        int[] nums = {1, 7, 3, 6, 5, 6};

        int totalSum = 0;
        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (leftSum == totalSum - leftSum - nums[i]) {
                System.out.println(i); // pivot index
                return;
            }
            leftSum += nums[i];
        }

        System.out.println(-1); // no pivot index
    }
}
