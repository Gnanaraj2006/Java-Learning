import java.util.Arrays;

public class merge {
    public static void main(String[] args) {
        int[] num1 = {1,2,3,0,0,0};
        int[] num2 = {3,4,5};

        int m = 3;
        int n = 3;

    }
    static void mergerw(int[] nums1, int m, int[] nums2, int n) {
        int[] arr = new int[m+n];

        for(int i=0;i < m; i++){

            arr[i]=nums1[i];
        }
        int j = 0;
        for(int i=m ;i<arr.length; i++){
            arr[i]=nums2[j];
            j++;
        }


    }
}
