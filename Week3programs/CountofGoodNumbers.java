class Solution {
    public int countGoodNumbers(long n) {
        long mod = 1_000_000_007L;
        long evenCount = (n + 1) / 2;
        long oddCount = n / 2;

        long evenWays = modPow(5L, evenCount, mod);
        long oddWays = modPow(4L, oddCount, mod);

        return (int) ((evenWays * oddWays) % mod);
    }

    long modPow(long base, long exp, long mod) {
        long result = 1L;
        base %= mod;

        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }

        return result;
    }
}