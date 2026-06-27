public class mergesorted {

    public static void main(String[] args) {
        int[] arr = {1,2,3,0,0,0};
        int[] arr1 = {2,5,6};
merge(arr,3,arr1,3);
    }
    static void merge(int[] nums1, int m, int[] nums, int n) {


                int i = m - 1;
                int j = n - 1;

                int k= m + n - 1;

                while(  j >=0){

                    if(j >=0 && nums1[i] < nums[j]){
                        nums1[k] = nums[j];
                        j--;
                    }
                    else if(i >=0 && nums1[i]> nums[j]){
                        nums1[k] = nums1[i];
                        i--;
                    }



                }
            }
        }         // always move


