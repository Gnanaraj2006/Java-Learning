class problems_based_on_Binary{
    public static void main(String[] args) {
        int[] nums = {2, 4, 4, 4, 6, 7, 8};
        int target = 4;

        int first = firstOccurrence(nums, target);
        int last = lastOccurrence(nums, target);

        System.out.println("First Occurrence = " + first);
        System.out.println("Last Occurrence  = " + last);
    }
     public static int firstOccurrence(int[] arr, int target) {
        int start = 0, end = arr.length - 1;
        int ans = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                ans = mid;      // store index
                end = mid - 1;  // go left
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return ans;
    }

    // Method to find last occurrence
    public static int lastOccurrence(int[] arr, int target) {
        int start = 0, end = arr.length - 1;
        int ans = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                ans = mid;       // store index
                start = mid + 1; // go right
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return ans;
    }
}
