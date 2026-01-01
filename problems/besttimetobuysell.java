public class besttimetobuysell {
    public static void main(String[] args) {


        int[] prices = {2,4,1};

        int min = prices[0];
        int profit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < min) {
                min = prices[i];
            }else{
                profit = Math.max(profit, prices[i] - min);
            }
        }

        System.out.println(profit);
    }
}
