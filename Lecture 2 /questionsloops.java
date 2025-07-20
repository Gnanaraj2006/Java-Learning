import java.util.Scanner;

public class questionsloops {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();

        // int max = num1;
        // if(num2>max){
        //     max = num2;
        // }
        // if (num3>max) {
        //     max = num3;
        // }
        // System.out.println(max);


        //ALTERNATIVELY WE CAN ALSO USE && 
        //AND MATH FUNCTIONS THERE ARE SO MANY WAYS TO GET A LARGEST NUMBER

        int max = Math.max(num3 , (Math.max(num1, num2)));System.out.println(max);
        












    }
    
}
