import java.util.TreeSet;

class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        int ans = Integer.MIN_VALUE;

        for (int top = 0; top < m; top++) {
            int[] rowSum = new int[n];
            for (int bottom = top; bottom < m; bottom++) {
                for (int c = 0; c < n; c++) {
                    rowSum[c] += matrix[bottom][c];
                }
                ans = Math.max(ans, maxSubarrayNoMoreThanK(rowSum, k));
                if (ans == k) {
                    return k;
                }
            }
        }

        return ans;
    }

    int maxSubarrayNoMoreThanK(int[] nums, int k) {
        TreeSet<Integer> prefixSums = new TreeSet<>();
        prefixSums.add(0);

        int runningSum = 0;
        int best = Integer.MIN_VALUE;

        for (int num : nums) {
            runningSum += num;
            Integer ceiling = prefixSums.ceiling(runningSum - k);
            if (ceiling != null) {
                best = Math.max(best, runningSum - ceiling);
            }
            prefixSums.add(runningSum);
        }

        return best;
    }
}