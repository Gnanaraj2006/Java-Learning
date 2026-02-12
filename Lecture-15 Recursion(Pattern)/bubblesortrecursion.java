import java.util.Arrays;

public class bubblesortrecursion {
    public static void main(String[] args) {

        int[] arr = {10,32,5,33,64};
        bubblerec(arr,0,4);
    }

    static void bubblerec(int[] arr,int c,int r){

        if (r==0){
            return;
        }

        if (c<r){
            if (arr[c]>arr[c+1]){
                int temp = arr[c+1];
                arr[c+1] = arr[c];
                arr[c] = temp;

            }
    bubblerec(arr,r,c+1);

        }
        else{
            bubblerec(arr,r-1,0);
        }


   }
}
