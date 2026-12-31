class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] diff = new int[n + 1];

        for (int[] shift : shifts) {
            int start = shift[0];
            int end = shift[1];
            int delta = (shift[2] == 1) ? 1 : -1;

            diff[start] += delta;
            diff[end + 1] -= delta;
        }

        StringBuilder result = new StringBuilder(n);
        int currentShift = 0;

        for (int i = 0; i < n; i++) {
            currentShift += diff[i];
            int netShift = ((currentShift % 26) + 26) % 26;
            char ch = (char) ('a' + (s.charAt(i) - 'a' + netShift) % 26);
            result.append(ch);
        }

        return result.toString();
    }
}