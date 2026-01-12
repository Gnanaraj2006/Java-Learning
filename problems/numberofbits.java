public class numberofbits {

    public static void main(String[] args) {
        System.out.println(number(000000100000001));
    }
    static int number(int n){
        int ones = 0;

        for(int i = 0; i < 32;i ++){
            ones +=n & 1;
            n = n >> 1;
        }
   return ones; }
}
