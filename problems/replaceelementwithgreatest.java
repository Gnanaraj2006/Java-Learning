import java.util.ArrayList;
import java.util.Arrays;

public class replaceelementwithgreatest {

    public static void main(String[] args) {
int[] arr = {17,18,5,4,6,1};

        System.out.println(Arrays.toString(array(arr)));
    }
    static int[] array(int[] arr){
        ArrayList<Integer> list = new ArrayList<>();
        int max = arr[arr.length -1] ;
//17,18,5,4,6,1
        //expected  [18,6,6,6,1,-1]
        for (int i=arr.length+2 ; i>=0; i--){

            if (max > arr[i-1])
            {
                int temp = arr[i+1];
                arr[i-1] = arr[i];
                max = temp;
            }


        }
    return arr;}
}
