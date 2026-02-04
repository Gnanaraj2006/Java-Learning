import java.lang.reflect.Array;
import java.util.ArrayList;

public class listsearch {
    public static void main(String[] args) {

        int[] arr = {1,2,3,4,4,6,7};
        int target = 4;

        ArrayList<Integer> result = findindex(arr, target, 0);
        System.out.println(result);
    }

    static ArrayList<Integer> findindex(int[] arr, int target, int index) {
        ArrayList<Integer> list = new ArrayList<>();

        if (index == arr.length) {
            return list;
        }

        if (arr[index] == target) {
            list.add(index);
        }

        ArrayList<Integer> ansFromBelow = findindex(arr, target, index + 1);
        list.addAll(ansFromBelow);

        return list;
    }

}
