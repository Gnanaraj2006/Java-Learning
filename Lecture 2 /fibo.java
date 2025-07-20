import java.util.Scanner;

public class fibo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int input = in.nextInt();
        int a = 0;
        int b = 1;
        int num = 0;
        
        while(num <=input){
            
            int temp = 0;
            temp = a;
            a = a+b;
            b = temp;
            num++;
System.out.println(a);
        }
       


    }
}
