import java.util.Arrays;

public class smallestdivisible {
    public static void main(String[] args) {
        int[] arr ={8,2,3,4,6};
        int k= 2;

        System.out.println(missingMultiple(arr,k));


    }
    static int missingMultiple(int[] arr, int k) {
        int count =1;
        Arrays.sort(arr);
        for(int i=0; i<arr.length; i++){
            if(arr[i]%k!=0){
                continue;
            }
            if(k*count==arr[i]){
                count++;

            }
            else{
                return k*count;
            }

        }

        return k*count;}
}
