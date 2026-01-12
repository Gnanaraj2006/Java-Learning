public class peak {
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,8,1,2};
        System.out.println(peak(arr));

    }
    static int peak(int[] arr){
        int start = 0;
        int end =  arr.length - 1;

        while(start<end){
            int mid = start + ( end - start)/2;

            if(arr[mid]>arr[mid+1]){
                return mid;
            }
            else if(arr[mid]<arr[mid-1]){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
   return start; }
}
