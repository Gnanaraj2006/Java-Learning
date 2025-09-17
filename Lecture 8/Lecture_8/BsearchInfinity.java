package Lecture_8;

public class BsearchInfinity {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5,7,9,12,32,54,76,87};
        int target = 1;
        System.out.println(chunks(arr, target));
    }
    static int chunks(int[] arr,int target){
        int start = 0; 
        int end = 1;
        while (target>arr[end]) {
            int temp = end + 1;
            end = end + (end - start +1)*2;
            start = temp;
        }
        return BinarySearch(arr, target, start, end);
    }
    static int BinarySearch(int[] arr,int target,int start,int end){
        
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