public class LargePrimeFactor {
    public static long largestPrimeFactor(long n) {

        long maxPrime = -1;

        // Step 1: Remove all factors of 2
        while (n % 2 == 0) {
            maxPrime = 2;
            n /= 2;
        }

        // Step 2: Check odd numbers
        for (long i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                maxPrime = i;
                n /= i;
            }
        }

        // Step 3: If n is prime and > 2
        if (n > 2) {
            maxPrime = n;
        }

        return maxPrime;
    }

    public static void main(String[] args) {
        long n = 13195;
        System.out.println(largestPrimeFactor(n)); // Output: 29
    }
}
