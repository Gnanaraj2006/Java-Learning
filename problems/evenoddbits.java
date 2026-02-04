import java.util.Arrays;

public class evenoddbits
{
    public static void main(String[] args) {
        System.out.println(Arrays.toString(evenOddBit(5)));
    }
    static int[] evenOddBit(int n) {
        int[] ans = new int[2];
        int even = 0;
        int odd = 0;
        while(n!=0){
            int rem = n % 2;

            if(rem==1){
                odd++;
            }
            else{
                even++;
            }

            n /= 2;
        }
        return new int[]{even, odd};
    }
}
