import java.util.*;
public class minoperationtoequal {
    public static void main(String[] args) {
        int[] arr = {5,2,5,4,5};
        System.out.println(minOperations(arr,2));
    }
   static int minOperations(int[] nums, int k) {
        for (int num : nums) {
            if (num < k) return -1;  // can't increase
        }

        Set<Integer> greater = new HashSet<>();
        for (int num : nums) {
            if (num > k) greater.add(num);
        }

        return greater.size();
    }

}
