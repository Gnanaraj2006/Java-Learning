public class HeavyTest {

    static long solve(int n) {
        if (n <= 1) return 1;

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += solve(n - 1);
        }
        return sum;
    }

    public static void main(String[] args) {
        int n = 12;   // increase slowly: 13, 14 (VERY HEAVY)

        long start = System.currentTimeMillis();
        long result = solve(n);
        long end = System.currentTimeMillis();

        System.out.println("Result: " + result);
        System.out.println("Execution Time: " + (end - start) + " ms");
    }
}
