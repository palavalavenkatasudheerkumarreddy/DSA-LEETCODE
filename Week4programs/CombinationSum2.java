import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> results = new ArrayList<>();
        backtrack(0, candidates, target, new ArrayList<>(), results);
        return results;
    }

    private void backtrack(
            int start,
            int[] candidates,
            int remaining,
            List<Integer> current,
            List<List<Integer>> results
    ) {
        if (remaining == 0) {
            results.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) {
                break;
            }
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            current.add(candidates[i]);
            backtrack(i + 1, candidates, remaining - candidates[i], current, results);
            current.remove(current.size() - 1);
        }
    }
}