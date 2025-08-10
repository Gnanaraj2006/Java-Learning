import java.util.Arrays;
import java.util.Scanner;


public class nwork {
    public static void main(String[] args) {
        int arr[] = {0,2,3,4,5,6};
        System.out.println(arr.length);

        //2nd metod of array usage in java
  Scanner in = new Scanner(System.in);
        int[] arr1 = new int[10];

        System.out.println("Enter 10 integers:");

        for (int i = 1; i < arr1.length; i++) {
            arr1[i] = in.nextInt();
        }
        System.out.println("You entered:");
        for (int i = 1; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

    }
    
}
