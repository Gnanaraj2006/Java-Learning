import java.util.Arrays;

public class multisearch2darray {
    public static void main(String[] args) {
        int[][] arr = {{1,2,34,5},
                    {21,32,43,5},
                    {4,3,9}};
        int target = 9;
        int[] ans = search(arr, target);
        System.out.println(Arrays.toString(ans));
       
    }
    static int[] search(int[][] arr,int target){
        for(int row = 0;row <arr.length;row++){
            for(int col = 0;col<arr[row].length;col++){
                if (arr[row][col]==target) {
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }
}
