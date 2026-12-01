class Solution {
    public double myPow(double x, int n) {
        long N = Math.abs((long) n);
        double ans = 1.0;
        double currentProduct = x;
        
        while (N > 0) {
            if ((N % 2) == 1) {
                ans *= currentProduct;
            }
            currentProduct *= currentProduct;
            N /= 2;
        }
        
        return n < 0 ? 1.0 / ans : ans;
    }
}