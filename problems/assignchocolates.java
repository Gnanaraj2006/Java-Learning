import java.util.Arrays;

public class assignchocolates {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        int[] chocolates = {1,1};
        System.out.println(findContentChildren(arr,chocolates));
    }

        static int findContentChildren(int[] children, int[] chocolates) {
            Arrays.sort(children);
            Arrays.sort(chocolates);
            int l = 0;
            int r = 0;

            while(l<=r){

                if(chocolates[l]>=children[r]){
                    r = r + 1;
                }
                l = l + 1;
            }
            return r; }

}
