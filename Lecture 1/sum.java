import java.util.Scanner;

public class sum{
    public static void main(String args[]){

    Scanner sum = new Scanner(System.in);
    System.out.print("give the num1 :");
    int num1 = sum.nextInt();
    System.out.print("give the num2 :");
    int num2 = sum.nextInt();
    int sum1 = num1 + num2 ;

    System.out.println("your sum of num1 and num2 is " + sum1);
    }
}