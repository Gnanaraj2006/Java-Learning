package medium;

public class findthevaluebetweentowarray {
    public static void main(String[] args) {
int[] arr1 = {4,5,8};
int[] arr2 = {10,9,1,8};
int d = 2;

        System.out.println(findTheDistanceValue(arr1,arr2,d));
    }

    static int findTheDistanceValue(int[] arr1, int[] arr2, int d) {

        int ans = 0;
        for (int i = 0; i < arr1.length; i++) {
            int count = 1;
            for (int j = 0; j < arr2.length; j++) {
                if (Math.abs(arr1[i] - arr2[j]) <= d) {
                    count = 0;
                }
                if (count == 0) {
                    count = 1;
                    ans++;
                } else {

                    break;
                }
            }
        }
        return ans;
    }
}