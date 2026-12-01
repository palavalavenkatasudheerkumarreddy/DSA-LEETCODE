import java.math.BigInteger;

class Solution {
    public int monkeyMove(int n) {
        int mod = 1000000007;
        int total = BigInteger.valueOf(2)
                .modPow(BigInteger.valueOf(n), BigInteger.valueOf(mod))
                .intValue();
        return (total - 2 + mod) % mod;
    }
}