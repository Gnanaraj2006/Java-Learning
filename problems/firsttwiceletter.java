import java.util.HashSet;
import java.util.Set;

public class firsttwiceletter {

    public static void main(String[] args) {
        String s = "abccbaac";
        System.out.println(twice(s));
    }

    static char twice(String s) {
        Set<Character> set = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (!set.add(c)) {
                return c;
            }
        }

        return 'a'; // will not reach as per problem constraint
    }
}



