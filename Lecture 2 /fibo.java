import java.util.Scanner;

public class fibo {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
            int input = inp.nextInt();
            int a = 0;
            int b = 1;
            int count = 2;       
            while(count <=input){ 
                int temp = b;
                b = b+a;
                a = temp;
                count++;
            }       
       System.out.println(b);


        }
}
