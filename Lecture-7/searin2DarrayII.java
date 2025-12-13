public class searin2DarrayII {
    public static void main(String[] args){
        int[][] arr = {{1,2,3,4},{3,5,7,8},{6,12,23,14}};
        int target = 12;
        boolean result = searchin2darray(arr,target);
        System.out.println(result);
    }
    static boolean searchin2darray(int[][] matrix,int target){
    int rows = matrix.length;
    int cols = matrix[0].length;

    int row = 0;
    int col = cols - 1;   // start at top-right

        while (row < rows && col >= 0) {
        int val = matrix[row][col];

        if (val == target) {
            return true;
        }
        else if (val > target) {
            col--;   // move left
        }
        else {
            row++;   // move down
        }
    }

        return false;
}
}
