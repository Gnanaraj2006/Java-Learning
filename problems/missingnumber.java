public class missingnumber {
    public static void main(String[] args) {
        int[] arr = {3,0,1};
        System.out.println(missingNumber(arr));
    }
    static int missingNumber(int[] arr) {


        for(int i = 0; i < arr.length;){
            int correct = arr[i];
            if(arr[i]<arr.length && arr[i] != arr[correct]){
                int temp = arr[i];
                arr[i] = arr[correct];
                arr[correct] = temp;
            }
            else{
                i++;
            }

        }
        for(int i = 0;i<arr.length;i++){
            if(i!=arr[i]){
                return i;
            }
        }



        return arr.length; }
}
