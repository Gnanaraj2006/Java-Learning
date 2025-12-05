public class Main {
    public static void main(String[] args) {
        int arr[] =  {10, 40, 20, 30,35};
        int firstlargest = Integer.MIN_VALUE;
        int secondlargest = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] > firstlargest) {
                secondlargest = firstlargest;
                firstlargest = arr[i];
            }

            if(arr[i] > secondlargest && arr[i] != firstlargest) {
                secondlargest = arr[i];
            }
        }

        System.out.println(secondlargest);
    }
}
