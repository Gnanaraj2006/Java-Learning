package questions;
public class sqrt_binary {
    public static void main(String[] args) {
        int x = 16; // change this number to test
        int result = sqrt(x);
        System.out.println("Square root of " + x + " = " + result);
    }
    static int sqrt(int x) {
        int odd = 1;
        int count = 0;
        while (x > 0) {
            x = x - odd;  
            odd = odd + 2; 
            count++;      
        }
        return count;
    }
}


