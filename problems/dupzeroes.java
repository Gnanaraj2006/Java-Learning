import java.util.Arrays;

public class dupzeroes {
    public static void main(String[] args) {
        int[] arr = {0,1,0,3,12};
        System.out.println(Arrays.toString(moveZeroes(arr)));
    }
   static int[] moveZeroes(int[] nums) {
        int start = 0;
        int end = start + 1;

        while(start < nums.length && end < nums.length){
            if(nums[start]==0 && nums[end]!=0){
                swap(start,end,nums);
                start++;
            }
            if(nums[end]==0){
                end++;
            }
        }
       return nums;
   }


   static void swap(int i,int j,int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
     }
}
