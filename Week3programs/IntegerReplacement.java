class Solution {
    public int integerReplacement(int n) {
        long num = n;
        int steps = 0;

        while (num > 1) {
            if ((num & 1L) == 0L) {
                num >>= 1;
            } else if (num == 3L || (num & 3L) == 1L) {
                num -= 1;
            } else {
                num += 1;
            }
            steps++;
        }

        return steps;
    }
}