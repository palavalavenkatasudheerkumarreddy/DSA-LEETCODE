class Solution {
    public int superPow(int a, int[] b) {
        int mod = 1337;
        int base = a % mod;
        int ans = 1;

        for (int digit : b) {
            ans = (powMod(ans, 10, mod) * powMod(base, digit, mod)) % mod;
        }

        return ans;
    }

    private int powMod(int x, int exp, int mod) {
        long res = 1;
        long cur = x % mod;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (res * cur) % mod;
            }
            cur = (cur * cur) % mod;
            exp >>= 1;
        }

        return (int) res;
    }
}