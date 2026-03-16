package medium;

import java.util.PriorityQueue;

public class kthlargestelement {

    public static void main(String[] args) {
int[] arr = {3,2,1,5,6,4};
int k = 2;
        System.out.println(kthlargest(arr,k));
    }
    static int kthlargest(int[] nums,int k){

        PriorityQueue<Integer> minheap = new PriorityQueue<>();

        for(int i=0; i<nums.length; i++){
            if(minheap.size()<k || minheap.peek()<nums[i]){
                minheap.add(nums[i]);
            }
            if(minheap.size()>k){
                minheap.poll();
            }



        }
        return minheap.poll();}
}
