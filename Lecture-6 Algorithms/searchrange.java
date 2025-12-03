public class searchrange {
    public static void main(String[] args) {
        int[] arr={1,24,53,32,4,21,1};
        int target = 21;
        int ans = linearsearch(arr, target, 4, 6);
        System.out.println(ans);
        
    }
    static int linearsearch(int[] arr, int target,int start,int end){
        if (arr.length==0) {
            return -1;
        }
        for(int index = start;index<=end;index++){
            if (target==arr[index]) {
                return index;
            }
            
        }
        
        return -1;
    }
}
