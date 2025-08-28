import java.util.ArrayList;
import java.util.Scanner;

public class arraylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        ArrayList<Integer> list = new ArrayList<Integer>(10);  

        // list.add(9);
        // list.add(12);
        // list.add(1323);
        // list.add(13324);
        // list.contains(1323);
        // System.out.println(list.contains(1323));

        for (int i = 0; i<5; i++) {
            list.add(sc.nextInt());

        }
        for(int i = 0; i<5;i++){
            System.out.println(list.get(i));
        }
        System.out.println(list);
    }
}
 