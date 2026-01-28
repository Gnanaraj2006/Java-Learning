import java.util.Scanner;

public class newton_raphson {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double n = sc.nextDouble();

        double x = n;
        double epsilon = 0.000001;

        while (true) {
            double root = 0.5 * (x + n / x);

            if (Math.abs(root - x) < epsilon) {
                System.out.println("Square root = " + root);
                break;
            }

            x = root;
        }
    }
}
