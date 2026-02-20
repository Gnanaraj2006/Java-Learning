import java.util.Arrays;

class max{
    public static void main(String[] args) {
        

        int[] arr = {1,2,3,62,10};


System.out.println(bs(arr));



    }
    static int bs(int[] arr){

        int start = 0;
        int end = arr.length - 1;

        while (start<=end) {
            int mid = (start + end) / 2;
            if(arr[mid]>arr[mid+1]){

                return arr[mid];
            }

            else if(arr[mid]<arr[mid+1]){
                start = mid  + 1;
            }
            else{
                end = mid - 1;
            }
        }
    return start;}
}