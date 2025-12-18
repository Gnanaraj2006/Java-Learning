import java.util.Arrays;

public class bubblesort {
    public static void main(String[] args) {
        int[] arr = {3,1,5,4,2,12,43};
        bubble(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void bubble(int[] arr) {
        boolean swapped;
        for (int i = 0; i < arr.length ; i++) {
            swapped = false;
            for (int j = 1; j < arr.length; j++) {

                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j];//this is the swap method
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                    swapped = true;
                }
            }

            if(swapped == false){
                break;
            }
        }


    }
}