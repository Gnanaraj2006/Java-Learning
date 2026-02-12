import java.util.HashSet;
import java.util.Set;

public class candies {
    static void main(String[] args) {
        Set<Integer> set = new HashSet<>();


        int[] arr = {1,1,2,3};


        for(int i=0 ;i <arr.length;i++){
            set.add(arr[i]);
        }


        System.out.println(set.size());}
}
