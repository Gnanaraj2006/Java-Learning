public class moveones {
    public static void main(String[] args) {
int[] arr = {1,0};

        moveZeroes(arr);
    }

    static void moveZeroes(int[] arr) {

        int start =0;
        int end = start;


        while(start < arr.length && end < arr.length){

            if(arr[start] ==0 && arr[end] != 0){
                swap(arr,start,end);
                start++;
                end++;
            }
            else if(arr[end] == 0 && arr[start]!=0){
                swap(arr,end,start);
                start++;
                end++;

            }
            else{
                end++;
            }
        }
    }
    static void swap(int[] nums, int i, int j){

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;

    }

}
