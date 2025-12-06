public class peakelement {
    public static void main(String[] args) {
        int[] arr = {1,2,3,5,8,9,10,12,2};
        int ans = peakeleme(arr);
        System.out.println(ans);
    }
    static int peakeleme(int[] arr){
        int start = 0;
        int end = arr.length - 1;

        while (start<end) {
            int mid = start+(end - start)/2;
            if (arr[mid]>arr[mid+1]) {
                end = mid;
            }
            else{
                start = mid  + 1;
            }

        }
        return start;
    }
    
}
