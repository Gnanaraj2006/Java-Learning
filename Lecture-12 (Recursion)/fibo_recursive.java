import java.util.Scanner;

public class fibo_recursive {
    public static void main(String[] args) {

        Scanner n = new Scanner(System.in);
        int input = n.nextInt();
        System.out.println(fibo(input));


    }
    static int fibo(int n){
    if (n < 2){
    return n;
   }

        return  fibo( n - 2) + fibo( n - 1);

    }
}
