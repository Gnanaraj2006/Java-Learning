public class ascendingordescending {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,7,6};
        System.out.println(ascen(arr,3));
    }
    static boolean ascen(int[] arr,int index){

        if (index==arr.length-1){
            return true;
        }

        return arr[index]<arr[index+1] && ascen(arr,index+1);
    }
}
