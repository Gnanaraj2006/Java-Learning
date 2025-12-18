
public class numberoccurencce {

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 2, 2, 3};
        int x = 2;
        int res = numberoccur(arr,x);
        System.out.println(res);
    }
    static int numberoccur(int[] arr,int x){
       int count = 0;;
       for (int i = 0; i < arr.length; i++) {
        if (arr[i]==x) {
            count++;
        }
       }

   return count; }
}