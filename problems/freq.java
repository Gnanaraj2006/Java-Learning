public class freq {
    public static void main(String[] args) {
        int[] arr = {4,4};
        System.out.println(firstUniqueEven(arr));

    }
    static int firstUniqueEven(int[] arr) {

        int[] freq = new int[100];
        for(int i=0; i< arr.length; i++){

            freq[arr[i]] = freq[arr[i]]+1;
        }
        for(int i=1; i< freq.length; i++){
            if (freq[i]!=2 && i%2==0 && freq[i]!=0) {
                return i;
            }
        }

        return -1;

    }

}
