public class second {

    public static void main(String[] args) {

        int[] arr = {12,34,2};
        System.out.println(second(arr));


    }
    static int second(int[] arr){

        int firstlarge = 0;
        int second = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i]>firstlarge){
                second = firstlarge;
                firstlarge = arr[i];
            }

        }
        int j=0;
        while (j < arr.length){
            if (arr[j] < firstlarge && arr[j]>second){;
                second = arr[j];
            }
            j++;
        }


   return second; }
}


