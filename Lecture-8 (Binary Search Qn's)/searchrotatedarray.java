public class searchrotatedarray {
   public static void main(String[] args) {
        int[] arr = {10,12,2,4,5,7,8,9};

    }
    static int rotatedsortedarray(int[] arr,int target){
       int start = 0;
       int end = arr.length - 1;
        int pivot = 0;
       while (start<=end){
           int mid = start + ( end - start)/2;

           if(arr[mid]>arr[mid+1] && arr[mid]<arr[mid-1]){
               pivot = mid;
               if(arr[mid]>target){
                   start = mid + 1;
               }
               else if{
                   end = mid - 1;
               }

           }
           if(arr[mid]<arr[mid+1] && arr[mid]>arr[mid - 1]){
               if(arr[mid]>target){
                   end = mid - 1;
               }
               else if{
                   start = mid + 1;
               }
               else{
                   return mid;
               }
           }
       }

    return -1;}

}
