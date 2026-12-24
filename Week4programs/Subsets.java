import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        // Every node in the recursion tree is a valid unique subset
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);                  // Include nums[i]
            backtrack(nums, i + 1, current, result); // Move forward to avoid duplicates
            current.remove(current.size() - 1);    // Backtrack (undo choice)
        }
    }
}