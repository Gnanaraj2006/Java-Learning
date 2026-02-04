public class linearsearch {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int target = 3;
        int index = 0;
        System.out.println(search(arr,target,index));
    }
    static int search(int[] arr,int target,int index){

        if (arr[index]==target){
            return index;
        }
    return search(arr,target,index+1);
    }
}
