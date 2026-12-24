import java.util.*;

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> results = new ArrayList<>();
        backtrack(0, s, new ArrayList<>(), results);
        return results;
    }

    private void backtrack(int start, String s, List<String> current, List<List<String>> results) {
        if (start == s.length()) {
            results.add(new ArrayList<>(current));
            return;
        }

        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                current.add(s.substring(start, end + 1));
                backtrack(end + 1, s, current, results);
                current.remove(current.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}