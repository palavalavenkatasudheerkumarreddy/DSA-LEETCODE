import java.util.*;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> results = new ArrayList<>();
        backtrack(0, nums, new ArrayList<>(), results);
        return results;
    }

    private void backtrack(int start, int[] nums, List<Integer> current, List<List<Integer>> results) {
        results.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            current.add(nums[i]);
            backtrack(i + 1, nums, current, results);
            current.remove(current.size() - 1);
        }
    }
}