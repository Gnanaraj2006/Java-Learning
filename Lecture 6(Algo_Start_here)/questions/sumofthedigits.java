package questions;
public class sumofthedigits {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{1,2,3},{1,3,5}};
        int ans = richorwealthnumber(arr);
        System.out.println(ans);
    }
    public static int richorwealthnumber(int[][] accounts){
        
        int ans = Integer.MIN_VALUE;
        for (int persons = 0; persons < accounts.length; persons++) {
            int sum = 0;
            for (int account = 0; account < accounts[persons].length; account++) {
                sum = sum+accounts[persons][account];
            }
            if (sum>ans) {
            ans = sum;
        }
        }
        
        
    return ans;
}
    
}
