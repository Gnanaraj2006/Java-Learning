import java.util.Scanner;

public class findthelargest_number {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a digits : ");
        int in = input.nextInt();

        System.out.println(largestNum(in));
       }
  static int largestNum(int n) {
        char[] digits = String.valueOf(n).toCharArray();
        int mark = digits.length;

        // Traverse from right to left
        for (int i = digits.length - 1; i > 0; i--) {
            if (digits[i] < digits[i - 1]) {
                digits[i - 1]--;
                mark = i;
            }
        }

        // Set all digits after mark to 9
        for (int i = mark; i < digits.length; i++) {
            digits[i] = '9';
        }

        return Integer.parseInt(new String(digits));
    }
}
