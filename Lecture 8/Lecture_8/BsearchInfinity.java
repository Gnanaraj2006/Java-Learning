package Lecture_8;

public class BsearchInfinity {
    public static void main(String[] args) {
        int[] arr = {1,3,4,5,6,7};
        int target = 4;
        int ans = BinarySearch(arr, target);
        System.out.println(ans);
    }
    static int BinarySearch(int[] arr,int target){
        int start = 0;
        int end = arr.length - 1;

        while (start<=end) {
            int mid = start+(end-start)/2;
            if (target==arr[mid]) {
                return mid;
            }
            else if(target<arr[mid]){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
            
        }
   return -1; }
}