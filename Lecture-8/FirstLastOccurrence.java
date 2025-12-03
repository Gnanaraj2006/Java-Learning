package Lecture_8;
public class FirstLastOccurrence {
    public static int firstOccurrence(int[] arr, int target) {
        int start = 0, end = arr.length - 1;
        int result = -1;
        
        while (start <= end) {
            int mid = start + (end - start) / 2;
//1, 2, 2, 2, 3, 4, 5, 5, 6
            if (arr[mid] == target) {
                result = mid;
                end = mid - 1; // Move left to find earlier occurrence
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return result;
    }

    // Function to find last occurrence
    public static int lastOccurrence(int[] arr, int target) {
        int start = 0, end = arr.length - 1;
        int result = -1;
        
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                result = mid;
                start = mid + 1; // Move right to find later occurrence
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3, 4, 5, 5, 6};
        int target = 2;

        int first = firstOccurrence(arr, target);
        int last = lastOccurrence(arr, target);

        if (first == -1 || last == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("First occurrence: " + first);
            System.out.println("Last occurrence: " + last);
        }
    }
}
