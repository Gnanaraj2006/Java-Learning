import java.util.Scanner;

public class isArmstrong {
    public static void main(String[] args) {
        // Scanner input = new Scanner(System.in);
        // int n = input.nextInt();
        // boolean ans = isArmstr(n);
        // System.out.println(ans);

        for(int i=100;i<=1000;i++){
            if (isArmstr(i)) {
               System.out.println(i+" "); 
            }
            
        }
    }
    static boolean isArmstr(int n){
        int original_value = n;
        int sum = 0;
        while (n>0) {
            int rem = n%10;
            n=n/10;
            sum = sum+rem*rem*rem;
        }
        if (sum==original_value) {
            return true;
        }
            // return false;
//     }
        // return sum;
        return false;
    }
}
