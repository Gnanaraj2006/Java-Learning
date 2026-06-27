/*
Easy
Topics
premium lock icon
Companies
Hint
You are given an integer array nums of length n.

An element at index i is called dominant if: nums[i] > average(nums[i + 1], nums[i + 2], ..., nums[n - 1])

Your task is to count the number of indices i that are dominant.

The average of a set of numbers is the value obtained by adding all the numbers together and dividing the sum by the total number of numbers.

Note: The rightmost element of any array is not dominant.


Input: nums = [5,4,3]

Output: 2


*/
public class countdominance {

    public static void main(String[] args) {


        int[] arr = {5,4,3};
        System.out.println(countDominant(arr));

    }

    static int countDominant(int[] arr){
// so here we have to find the avg so i have to find the total and then sum by the lenegth
        int n = arr.length -1;
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }
//total is 12

        int count =0;
        for (int i = 0; i < arr.length-1; i++) {
            int curr = arr[i];//5
         total -= curr;
            double avg = (total)/(n-i);//7/2

            if ( curr > avg) {
                count++;
            }


        }

        return count;
    }
}
