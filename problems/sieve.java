import java.util.*;

public class sieve {
    public static List<Long> Sieve(long limit) {
        int segSize = (int) Math.sqrt(limit) + 1;

        // Base sieve
        boolean[] base = new boolean[segSize + 1];
        Arrays.fill(base, true);
        base[0] = base[1] = false;
        for (int p = 2; (long) p * p <= segSize; p++)
            if (base[p])
                for (int m = p * p; m <= segSize; m += p)
                    base[m] = false;

        List<Integer> basePrimes = new ArrayList<>();
        for (int i = 2; i <= segSize; i++)
            if (base[i]) basePrimes.add(i);

        List<Long> primes = new ArrayList<>();
        for (int p : basePrimes) primes.add((long) p);

        // Segment sieve
        boolean[] seg = new boolean[segSize + 1];
        for (long lo = segSize + 1; lo <= limit; lo += segSize) {
            long hi = Math.min(lo + segSize - 1, limit);
            int len = (int) (hi - lo + 1);

            Arrays.fill(seg, 0, len, true);

            for (int p : basePrimes) {
                long start = Math.max((long) p * p,
                        ((lo + p - 1) / p) * p);
                for (long j = start; j <= hi; j += p)
                    seg[(int) (j - lo)] = false;
            }

            for (int i = 0; i < len; i++)
                if (seg[i]) primes.add(lo + i);
        }

        return primes;
    }

    public static void main(String[] args) {
        List<Long> primes = Sieve(1_0L);
        System.out.println("Count: " + primes.size());
        System.out.println("Largest: " + primes.get(primes.size() - 1));
    }
}