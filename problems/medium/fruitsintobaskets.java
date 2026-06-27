package medium;

import java.util.HashSet;
import java.util.Set;

public class fruitsintobaskets {

    public static void main(String[] args) {
int[] arr = {3,3,3,1,2,1,1,2,3,3,4};
        System.out.println(totalFruit(arr));
    }
    static int totalFruit(int[] fruits) {
        Set<Integer> set = new HashSet<>();
        int maxlen =0;
        int i =0;
        int j = 0;
        while(i < fruits.length && j<fruits.length){
            int type =0;
            set.add(fruits[j]);
            int curr =0;
            int ndcurr =0;
            if(set.contains(fruits[j]) && set.size() <=2){
                System.out.print(fruits+ " ");
                maxlen = Math.max( j - i+1 , maxlen);
                type++;
                System.out.print(maxlen + " ");
                j++;
                continue;
            }
            else{
                set.remove(fruits[i]);
                i++;

            }



        }


        return maxlen;}



}
