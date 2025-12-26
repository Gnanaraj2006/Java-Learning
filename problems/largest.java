public class largest {
    public static void main(String[] args) {
        int largest = 0;
        int seclargest=0;
        int[] arr = {2,4,5,67,56};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>largest){
                seclargest = largest;
                largest = arr[i];
            }
           else if (arr[i]>seclargest && seclargest!=largest){
                seclargest = arr[i];
            }

        }


        System.out.println(seclargest); }
}
