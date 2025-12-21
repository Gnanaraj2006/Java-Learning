import java.util.Arrays;

public class Demo2 {
    public static void main(String[] args) {

        int[] arr= {16, 17, 4, 3, 5, 2};//output 17, 5, 2

    int[] temp = new int[arr.length];
        int k = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean great = true;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i]<=arr[j]){
                    great = false;
                    break;
                }
                }
            if (great){
                temp[k] = arr[i];
                k++;


            }



          }
        System.out.println(Arrays.toString(temp)); }

}
