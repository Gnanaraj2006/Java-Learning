public class findinmountainarray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 2, 1};
        int target = 3;
        int peak = peakelement(arr);
        int asc = binary_search(arr, target, 0, peak);
        int desc = binary_search(arr, target, peak + 1, arr.length - 1);
        System.out.println(peak);
    }

    static int peakelement(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] < arr[mid + 1]) {
                start = mid + 1;
            } else if (arr[mid] > arr[mid + 1]) {
                end = mid;

            }
        }

        return start;
    }

    static int binary_search(int[] arr, int target, int start, int end) {

        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (isAsc) {
                if (target < arr[mid]) end = mid - 1;
                else start = mid + 1;
            } else {
                if (target > arr[mid]) end = mid - 1;
                else start = mid + 1;
            }
        }
        return -1;
    }
}