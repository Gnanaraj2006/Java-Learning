public class FirstLastLinear {
    public static void main(String[] args) {
        int[] arr = {2, 4, 4, 4, 5, 7, 9};
        int target = 4;

        int first = -1;
        int last = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                if (first == -1) first = i; // first occurrence
                last = i;                   // keeps updating → last occurrence
            }
        }

        System.out.println("First: " + first);
        System.out.println("Last: " + last);
    }
}
