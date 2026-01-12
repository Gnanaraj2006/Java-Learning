public class search {
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,1,2};
        System.out.println(searchrotated(arr,0));
    }
    static int searchrotated(int[] arr,int target){
        int start = 0;
        int end = arr.length - 1;

        while(start<=end){
            int mid = start + (end - start)/2;
            if (target>=arr[start]) {
                if (arr[mid] > arr[start] && arr[mid] > target) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
            else{
                if (target<=arr[end] && arr[mid]>arr[start]){
                    start = mid + 1;
                }
                else{
                    end = mid - 1;
                }
            }

        }
   return end; }
}
