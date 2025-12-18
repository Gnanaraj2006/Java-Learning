public class subarrayproduct {
    public static void main(String[] args) {
        int[] arr = {10,5,2,6};
        int k = 100;
        int res = product(arr,k);
        System.out.println(res);
    }
    static int product(int[] arr,int k){
    int ans = 1;


        for (int i = 0; i < arr.length ; i++) {
            int count = 1;
            for(int j = 1;j< arr.length;j++){
                if(arr[j]*arr[j-1]*arr[j+1]<k){
                    count = 1;
                } else if (arr[j]*arr[j-1]<k) {
                    count++;
                }
                ans+=count;
            }
        }



    return ans;}
}
