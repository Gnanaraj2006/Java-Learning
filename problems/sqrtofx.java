public class sqrtofx {
    public static void main(String[] args) {

        int val = 25;

        int start = 1;
        int end = val;
int ans = 1;
        while (start <= end) {
            int mid = (start+end)/ 2;
            if (mid*mid<=val) {
                ans = mid;
                start = mid+1;

            }
            else {
                end = mid-1;
            }

        }
        System.out.println(end);
    }
}