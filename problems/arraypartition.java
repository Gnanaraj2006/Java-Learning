import java.util.Arrays;

public class arraypartition {
    public static void main(String[] args) {
        int[] arr = {1,4,3,2};
        System.out.println(arra(arr));
    }
    static int arra(int[] nums){
        Arrays.sort(nums);
        int res=0;
        for(int i=0;i<nums.length;i+=2)
        {
            res+=nums[i];
        }
        return res;
    }

}
