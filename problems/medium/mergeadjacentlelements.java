package medium;

import java.util.*;


public class mergeadjacentlelements {

    public static void main(String[] args) {
int[] arr = {4,1,1,2};
        System.out.println(mergeAdjacent(arr));




    }
    static List<Long> mergeAdjacent(int[] nums) {
        Deque<Long> stack = new ArrayDeque<>();


        for(int i=0; i<nums.length; i++){
            long curr = nums[i];

            while(!stack.isEmpty() && curr==stack.peekLast() ){
                curr+=stack.pollLast();
            }
            stack.addLast(curr);
        }


        return new ArrayList<>(stack);
    }
}
