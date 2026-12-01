class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        boolean negative = (dividend < 0) ^ (divisor < 0);

        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        long quotient = 0;

        while (a >= b) {
            int shift = 0;
            while (a >= (b << (shift + 1))) {
                shift++;
                }
            a -= (b << shift);
            quotient += (1L << shift);
        }

        long result = negative ? -quotient : quotient;
        return (int) result;
    }
}