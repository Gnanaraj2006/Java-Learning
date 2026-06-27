package medium;

public class stringreversemedium {
    public static void main(String[] args) {

       String s = "the sky is blue";
        System.out.println(reverseWords(s));
    }

       static String reverseWords(String s) {
            String[] arr = s.trim().split("\\s+");


            String ans = "";

            for(int i=arr.length-1; i>0; i--){
                ans += arr[i] +" ";
            }




            return ans+arr[0];  }

}
