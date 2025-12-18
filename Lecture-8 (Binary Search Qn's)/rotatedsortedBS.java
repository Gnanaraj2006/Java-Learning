public class rotatedsortedBS {
    public static void main(String[] args) {
        int[] arr = {4,5,6,0,1,2,3};
        int pivot = findpivot(arr);
        int target = 6;
        int start = 0;
        int end = arr.length - 1;
        if (pivot==target){
            System.out.println(pivot);
        }
        if (pivot==-1){
            //we have to do a normal binary search
            int norm = binarysearch(arr,start,end, target);
            System.out.println(norm);
        }
        else if (target > arr[start]) {
            int res = binarysearch(arr,start,pivot,target);
            System.out.println(res);
        } else if (target<arr[end]) {
            int res1 = binarysearch(arr,pivot,end,target);
            System.out.println(res1);
        }
    }
    static int findpivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start)/2;
            if (arr[start]>arr[mid] && arr[mid]>arr[mid+1]){
                return mid;
            } else if (arr[start]>arr[mid] && arr[mid]<arr[mid - 1]) {
                return mid - 1;
            }
        }
   return -1; }

    static int binarysearch(int[] arr, int start,int end, int target){

        while (start<=end) {
            int mid = start+(end - start)/2;
            if(arr[mid]==target){
                return mid;
            } else if (target<arr[mid]) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }
   return -1; }

}
