package medium;

public class grumpystore {
    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 2, 1, 1, 7, 5};
        int[] grump = {0, 1, 0, 1, 0, 1, 0, 1};
        int k = 3;

        System.out.println(maxSatisfied(arr, grump, k));


    }

    static int maxSatisfied(int[] arr, int[] grumpy, int k) {

        int j = 0;
        int i = 0;
        int sum = 0;
        int max = 0;
        int notgrumpsum = 0;
        while (i < arr.length) {


            if (grumpy[i] != 1) {
                notgrumpsum += arr[i];
            }
            if (grumpy[i] == 1){
                sum += arr[i];
            }
            if (i - j + 1 == k) {
                max = Math.max(sum, max);
                if (grumpy[j] == 1) {
                    sum -= arr[j];
                }

                j++;
            }



            i++;
        }

        return notgrumpsum + max;
    }

}