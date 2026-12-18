package dsa04.stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class BalancedParentheses {
    public static boolean isBalanced(String brackets) {
        Deque<Character> openings = new ArrayDeque<>();
        for (char bracket : brackets.toCharArray()) {
            switch (bracket) {
                case '(', '[', '{' -> openings.push(bracket);
                case ')', ']', '}' -> {
                    char expected = switch (bracket) {
                        case ')' -> '(';
                        case ']' -> '[';
                        default -> '{';
                    };
                    if (openings.isEmpty() || openings.pop() != expected) {
                        return false;
                    }
                }
                default -> throw new IllegalArgumentException("Only ()[]{} are accepted");
            }
        }
        return openings.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("{[()]}")); // true
    }
}
