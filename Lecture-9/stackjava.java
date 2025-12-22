import java.util.Stack;

public class stackjava {

    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                        (ch == ']' && top != '[') ||
                        (ch == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
    // 🔹 main method to run in IDE
    public static void main(String[] args) {

        String s1 = "({[]})";
        String s2 = "([)]";

        System.out.println(isBalanced(s1)); // true
        System.out.println(isBalanced(s2)); // false
    }
}

