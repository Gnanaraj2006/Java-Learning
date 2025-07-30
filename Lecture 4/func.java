import java.util.Scanner;

public class func{
    public static void main(String[] args) {
        greet();

        String ans = string();
        System.out.println(ans);

        System.out.println(number(2, 12));
        
     }

    static void greet(){
        Scanner in = new Scanner(System.in);
        String str = in.next();
        System.out.println(str);

    }
    static String string(){
        Scanner str = new Scanner(System.in);
        String input = str.next();
        return input;
    }
    //Pass the value of numbers when you call the method in main()

    static int number(int a , int b){
        int sum = a + b;
        return sum;
    }
}


