public class palindrome {
    public static void main(String[] args) {

        int pal = 121;
        int temp = pal;
        int reverse = 0;
        while(pal>0){

            int rem = pal%10;
            reverse = reverse*10+rem;
            pal = pal/10;
        }

        if (temp==reverse){
            System.out.println("It is palindrome number");
        }
    }
}
