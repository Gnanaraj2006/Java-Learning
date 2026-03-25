public class canplaceflowers {

    public static void main(String[] args) {
int[] arr = {1,0,0,0,1};
        System.out.println(canPlaceFlower(arr,1));


    }
    static boolean canPlaceFlower(int[] arr, int n) {


        int count = 0;

        for(int i = 0; i < arr.length; i++){

            int left = (i == 0) ? 0 : arr[i - 1];
            int right = (i == arr.length - 1) ? 0 : arr[i + 1];

            if(arr[i] == 0 && left == 0 && right == 0){
                arr[i] = 1;
                count++;

                if(count >= n) return true; // early exit
            }
        }

        return count >= n; }
}
