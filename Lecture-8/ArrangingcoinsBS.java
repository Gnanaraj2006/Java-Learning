import java.util.Scanner;

public class ArrangingcoinsBS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(arrangeCoins(n));
    }
    static int arrangeCoins(int n) {
        long low = 1, high = n;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            long coins = mid * (mid + 1) / 2;

            if (coins <= n) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return (int) high;
    }

}
