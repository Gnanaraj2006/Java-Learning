public class rough {
    public static void main(String[] args) {
        //Your Code goes here!
        int x = 121;
        int temp = x;
        int rev = 0;
        while (x>0){
            int last_digit = x % 10;
            rev = rev*10+last_digit;
            x /= 10;
        }
        if (temp==rev){
            System.out.println("it is palindrome");
        }
        else{
            System.out.println("it is not palindrome");
        }
    }}
