import java.util.Arrays;

public class jumpgame {

    public static void main(String[] args) {



        int[] arr = {2,3,1,1,4};

        System.out.println(the_jump(arr));
        ;
    }

    static boolean the_jump(int[] arr ){

        int max = 0;


        for (int i = 0; i < arr.length; i++) {


            if (i > max) {
                return false;
            }
else {
    max = Math.max(max, arr[i] + 1);
            }
        }
   return true; }

}
