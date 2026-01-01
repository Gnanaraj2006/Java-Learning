import java.util.Arrays;

public class cyclicsort {
    public static void main(String[] args) {

        int[] arr = {3,4,1,2};
        cyclic(arr);
        System.out.println(Arrays.toString(arr));

    }

    static void cyclic(int[] arr){
        int index = 0;



        while(index<arr.length){
            int correct = arr[index] - 1;
            if (arr[index]!=arr[correct]){
                swap(arr,index,correct);
            }
            else {
                index++;
            }
        }
    }

    static void swap(int[] arr,int first,int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
