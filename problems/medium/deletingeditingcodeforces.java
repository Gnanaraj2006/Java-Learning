import java.util.*;

public class deletingeditingcodeforces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            String wish = sc.next();

            int[] wishCount = new int[26];
            for (int i = 0; i < wish.length(); i++) {
                wishCount[wish.charAt(i) - 'A']++;
            }


            int wishIndex=wish.length() - 1;
            boolean isValid = true;

            for (int i = s.length()-1;i>=0;i--) {
                char ch = s.charAt(i);

                if (wishIndex >=0 && ch==wish.charAt(wishIndex)) {
                    wishCount[ch-'A']--;
                    wishIndex--;
                }
                else if (wishCount[ch - 'A'] > 0) {
                    isValid= false;
                    break;}
            }

            if (isValid && wishIndex==-1) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}