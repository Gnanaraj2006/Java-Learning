import java.util.*;
public class prime {
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

     
            if (n%2==0) {
                System.out.println("not palindrome");
            }
         for (int i = 2; i < n; i++) {
            if (n % n==1) {
                System.out.println("palindrome");
            }
            
         }

        }
    }

