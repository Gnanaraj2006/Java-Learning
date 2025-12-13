public class searchin2Darray {
    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3, 4},
                {6, 10, 11, 12},
                {21, 34, 56, 78}};
int target = 99;
boolean result = twoD_search(matrix,target);
        System.out.println(result);
    }
static boolean twoD_search(int[][] arr,int target){
    int rows = arr.length - 1;
    int coloumn = arr[0].length;
        int start = 0;
        int end = rows * coloumn - 1;

        while (start<=end){
            int mid = start+(end - start)/2;

            int row = mid/coloumn;
            int col = mid%coloumn;

            if (arr[row][col]==target){
                return true;
            } else if (arr[row][col]>target) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }


    return false;
}
}