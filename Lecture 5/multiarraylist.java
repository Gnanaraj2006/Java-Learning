import java.util.ArrayList;

public class multiarraylist {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>(500);

        // initialize 500 inner lists
        for (int i = 0; i < 500; i++) {
            list.add(new ArrayList<>());  // add an empty inner list
        }

        // Add some values
        list.get(0).add(10);
        list.get(1).add(20);
        list.get(2).add(30);

        System.out.println(list);
    }
}
