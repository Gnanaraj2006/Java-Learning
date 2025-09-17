package questions;

public class count_occur {
    public static void main(String[] args) {
        int[] arr = {1,4,5,7,34,7};
        int target = 7;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (target == arr[i]) {
                count++;
            }//Understanding is important here
        }
        System.out.println(count);
    }
    
}
