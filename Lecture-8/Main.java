public class Main {

    public static void main(String[] args) {
        int[][] accounts = {
            {1, 2, 3},
            {3, 2, 1},
            {4, 5, 1}
        };

        Solution obj = new Solution();
        int ans = obj.maximumWealth(accounts);
        System.out.println("Maximum Wealth = " + ans);
    }
}

class Solution {
    public int maximumWealth(int[][] accounts) {
        int ans = 0;

        for (int[] person : accounts) {
            int sum = 0;
            for (int money : person) {
                sum += money;
            }
            ans = Math.max(ans, sum);
        }

        return ans;
    }
}
