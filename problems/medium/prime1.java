package medium;// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class prime1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n  = sc.nextInt();

        if(prime(n) == true){
            System.out.println("It is prime");
        }
        else if(!prime(n)){
            System.out.println("It is a not primenumber");
        }

    }

    static boolean prime(int n){

        if(n == 1){
            return false;
        }

        for(int i=2; i<n; i++){

            if(n %i ==0){
                return false;
            }
        }
        return true;}
}