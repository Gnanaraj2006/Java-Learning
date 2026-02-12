import java.util.Arrays;

public class buildarrayperm {
    public static void main(String[] args) {
        int[] arr = {0,2,1,5,3,4};

        System.out.println(Arrays.toString(buildArray(arr)));
    }
    static int[] buildArray(int[] nums) {
        for (int i = 0; i < nums.length; i++){
            nums[i] += (100 * (nums[nums[i]] % 100));

        }
        for (int i = 0; i < nums.length; i++){
            nums[i] /= 100;
        }
        return nums;
    }


}
