public class smoothdescent {
    public static void main(String[] args) {
        int[] arr = {3,2,1,4};
        long res = pricesdescent(arr);
        System.out.println(res);
    }
    static long pricesdescent(int[] prices){

        long ans=1,count=1;
        for(int i=1;i<prices.length;i++){
            if(prices[i]+1==prices[i-1]) {
                count++;
            }
            else {
                count = 1;
            }
            ans+=count;
        }

        return ans;}
}
