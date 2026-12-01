import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : expression.toCharArray()) {
            if (c == ',') {
                continue;
            } else if (c != ')') {
                stack.push(c);
            } else {
                boolean hasTrue = false;
                boolean hasFalse = false;

                while (stack.peek() != '(') {
                    char val = stack.pop();
                    if (val == 't') hasTrue = true;
                    if (val == 'f') hasFalse = true;
                }

                stack.pop(); // remove '('
                char op = stack.pop(); // '!', '&', or '|'

                boolean res;
                if (op == '!') {
                    res = !hasTrue;
                } else if (op == '&') {
                    res = !hasFalse;
                } else {
                    res = hasTrue;
                }

                stack.push(res ? 't' : 'f');
            }
        }

        return stack.pop() == 't';
    }
}