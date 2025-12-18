public class firstandlastoccur {
    public static void main(String[] args) {
        int[] arr = {1,2,2,2,3,4,6};
        int target = 2;
        System.out.println(firstoccur(arr,target));
    }
    static int firstoccur(int[] arr,int target){
        int start = 0;
        int end = arr.length - 1;
        int ans = 0;
        while (start<=end){
            int mid = start+(end - start)/2;
            if (arr[mid]>=target){
                end = mid - 1;
            }
            else {
                start = mid + 1;

            }
        }
   return start; }
}
