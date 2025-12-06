class duplicateremoveelement {
    public static void main(String[] args){
int arr[] = {1,1,2,2,3,3,4,4,5};

int ans = removeElement(arr);
System.out.println(ans);
    }
    static int removeElement(int[] nums) {
        int j = 0;
        

        for(int i = 0; i<nums.length;i++){
            int count = 1;
            for(j = 1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;

                    if(count==2){
                        nums[j] = nums[i];
                    }
                }
            }
        }

        return j;}
            }
