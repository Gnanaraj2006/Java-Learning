public class InfiniteArraySearch {
    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 10, 15, 20, 30, 40, 50, 70, 90, 100}; // assume infinite
        int target = 70;

        int pos = findPosition(arr, target);
        System.out.println("Position: " + pos);
    }

    static int findPosition(int[] arr, int target) {
        int start = 0;
        int end = 1;

        // Expand box until arr[end] >= target
        while (end < arr.length && arr[end] < target) {
            int newStart = end + 1;
            end = end + (end - start + 1) * 2;   // doubling size
            start = newStart;
            if (end >= arr.length) end = arr.length - 1; // avoid overflow for demo
        }

        return binarySearch(arr, target, start, end);
    }

    static int binarySearch(int[] arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                start = mid + 1;
            else
                end = mid - 1;
        }
        return -1;
    }
}
