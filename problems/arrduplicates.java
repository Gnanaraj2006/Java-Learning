import java.util.*;
public class arrduplicates {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 2, 3};
      Arrays.sort(arr);
        int j = 0;
        for(int i = 0;i<arr.length - 1;i++){
            if(arr[i]==arr[i-1]){
                arr[i]=arr[j];
    }
        }}}
