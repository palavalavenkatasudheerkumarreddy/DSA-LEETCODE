
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

class Solution {
    public String countOfAtoms(String formula) {
        int n = formula.length();

        Deque<Map<String, Integer>> stack = new ArrayDeque<>();
        stack.push(new HashMap<>());

        int i = 0;

        while (i < n) {
            char ch = formula.charAt(i);

            if (ch == '(') {
                stack.push(new HashMap<>());
                i++;
            } 
            else if (ch == ')') {
                Map<String, Integer> inner = stack.pop();
                i++;

                int mult = 0;

                while (i < n && Character.isDigit(formula.charAt(i))) {
                    mult = mult * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (mult == 0) {
                    mult = 1;
                }

                Map<String, Integer> parent = stack.peek();

                for (Map.Entry<String, Integer> entry : inner.entrySet()) {
                    int total = entry.getValue() * mult;

                    parent.put(entry.getKey(),
                        parent.getOrDefault(entry.getKey(), 0) + total);
                }
            } 
            else {
                int start = i;
                i++;

                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    i++;
                }

                String atom = formula.substring(start, i);

                int count = 0;

                while (i < n && Character.isDigit(formula.charAt(i))) {
                    count = count * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (count == 0) {
                    count = 1;
                }

                Map<String, Integer> current = stack.peek();

                current.put(atom,
                    current.getOrDefault(atom, 0) + count);
            }
        }

        TreeMap<String, Integer> sorted = new TreeMap<>(stack.peek());

        StringBuilder sb = new StringBuilder();

        for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
            sb.append(entry.getKey());

            if (entry.getValue() > 1) {
                sb.append(entry.getValue());
            }
        }

        return sb.toString();
    }
}
