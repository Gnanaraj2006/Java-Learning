class Solution {
    public boolean validMountainArray(int[] arr) {


        if(arr.length<3){
            return false;
        }
        int n = arr.length;
        int peakelement = peak(arr);
        if (peakelement == 0 || peakelement == n - 1) {
            return false;
        }

        for(int i = 1;i<=peakelement;i++){
            if(arr[i]<=arr[i-1]){
                return false;
            }
        }

        for(int j = peakelement+1;j<n;j++){
            if(arr[j]>=arr[j-1]){
                return false;
            }

        }

        return true;}

    private int peak(int[] arr){

        int start = 0;
        int end = arr.length - 1;

        while(start<end){
            int mid = start + (end - start)/2;

            if(arr[mid]<arr[mid+1]){
                start = mid + 1;
            }
            else{
                end = mid;
            }
        }
        return start;
    }
}