public class find_all_numbers_disappeared_in_an_array {
    public static void main(String[] args) {
                //   0   1  2  3  4  5   6  7
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        //5,6
        int i = 0;
        while(i < nums.length){
            int correct = nums[i] - 1;
            if (nums[i] != nums[correct]){
                int temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }
            else {
                i++;
            }


        }
        for (int j = 0; j < nums.length; j++) {
            if (nums[j]!=j+1){
                System.out.println(j+1);

            }
        }


    }
}
