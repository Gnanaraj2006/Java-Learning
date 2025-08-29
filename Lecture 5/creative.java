import java.util.Arrays;

public class creative {
    public static void main(String[] args) {
        int[] arr = {1,4,4,64,23};
    //     int max = arr[0];
    //     for(int i = 0; i<arr.length; i++){
    //         if(arr[i]>max){
    //             max = arr[i];
    //         }

    //     }
    // System.out.print(max);
     Arrays.sort(arr);
        int count = 1;
        
        for(int i=1;i<arr.length;i++){
            if(arr[i]!=arr[i - 1]){
                count++;
            }
        }
        System.out.println(count);
}
}
