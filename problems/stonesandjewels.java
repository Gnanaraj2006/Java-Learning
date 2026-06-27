import java.util.HashSet;
import java.util.Set;

public class stonesandjewels {
    public static void main(String[] args) {

        String s = "aA";
        String stones = "aAAbbbb";

        System.out.println(numJewelsInStones(s, stones));


    }


    static int numJewelsInStones(String jewels, String stones) {
        int count = 0;

        Set<Character> set = new HashSet<>();
        for (int i = 0; i < stones.length(); i++) {
            if (i < jewels.length()) {
                set.add(jewels.charAt(i));
            }
            if (set.contains(stones.charAt(i))) {
                count++;
            }
        }


        return count;
    }

    void main() {
    }
}