import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        return compute(expression, new HashMap<>());
    }

    private List<Integer> compute(String expr, Map<String, List<Integer>> memo) {
        if (memo.containsKey(expr)) {
            return memo.get(expr);
        }

        List<Integer> results = new ArrayList<>();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if (ch == '+' || ch == '-' || ch == '*') {
                List<Integer> left = compute(expr.substring(0, i), memo);
                List<Integer> right = compute(expr.substring(i + 1), memo);

                for (int a : left) {
                    for (int b : right) {
                        if (ch == '+') {
                            results.add(a + b);
                        } else if (ch == '-') {
                            results.add(a - b);
                        } else {
                            results.add(a * b);
                        }
                    }
                }
            }
        }

        if (results.isEmpty()) {
            results.add(Integer.parseInt(expr));
        }

        memo.put(expr, results);
        return results;
    }
}