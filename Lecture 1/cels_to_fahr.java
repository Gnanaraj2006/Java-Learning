import java.util.Scanner;

public class cels_to_fahr {
    public static void main(String[] args) {

        Scanner celcius_ = new Scanner(System.in);
        System.out.print("Please enter the temperature :");
        float celsius = celcius_.nextFloat();
        
        float fahrenheit = (celsius*9/5) + 32;
        System.out.println("the celsius to fahrenheit is "+ fahrenheit);

    }
    
}
