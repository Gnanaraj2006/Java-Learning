public class OrderAgnostic {
    public static void main(String[] args) {
        int[] arr = {1,2,4,6,7,9,12};
        int ans = orderAgnostic(arr, 7);
        System.out.println(ans);  // should print index of 21
    }
    static int orderAgnostic(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        boolean asc = arr[start] < arr[end];
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;  // found
            }//int[] arr = {58, 32, 21, 11, 2, 1};
            if (asc) {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else { // descending
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return -1; // not found
    }
}
