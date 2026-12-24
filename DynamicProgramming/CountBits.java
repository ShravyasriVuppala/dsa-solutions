class Solution {
    public int[] countBits(int n) {
        // right shift and get the previously computed value
        // add it with last bit
        int[] dp = new int[n+1];

        for(int i = 1; i <= n; i++){
            dp[i] = dp[i >> 1] + (i & 1);
        }

        return dp;
    }
}