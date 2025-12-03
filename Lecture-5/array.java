import java.util.Arrays;
import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //DIRECT ARRAY DECLARATION

        int[] arr = {1, 2, 3, 4};
        System.out.println(Arrays.toString(arr));//1st method



        String[] hello = new String[5];
        
        for(int i =0; i<hello.length; i++){
            hello[i] = in.next();
            //MODIFY
            hello[2] = "krish";
        }
        System.out.println(Arrays.toString(hello));
    }
    
}
