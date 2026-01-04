public class findpositivecyclic_sort {
    public static void main(String[] args) {
        int[] arr = {2,3,-1};
        int i= 0;
        while(arr[i]>=arr.length){
            int correct = arr[i] - 1;

            if (arr[i]>0 && arr[i]<=arr.length && arr[i]!=arr[correct]){
                int temp = arr[correct];
                arr[correct] = arr[i];
                arr[i] = temp;
            }
            else {
                i++;
            }
        }

        for (int j = 0; j < arr.length; j++) {
            if (arr[j]!=j+1){
                System.out.println(j+1);
            }
        }
    }
}
