package questions;

public class evenoroddinarray {
    public static void main(String[] args) {
        int[] arr = {437,315,322,431,686,264,442};
        System.out.println(findNumbers(arr));
    }
    static int findNumbers(int[] arr){
        int count = 0;
        
      for (int index = 0; index < arr.length; index++) {
        int digits = 0;
          int nums = arr[index];
          while(nums>0){
            digits++;
            nums = nums/10;
          }
        if (digits%2==0) {
            count++;
           
        }
      }
      return count;
    }
    
}
