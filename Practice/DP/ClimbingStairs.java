class Solution {
    public int climbStairs(int n) {
        // dp[i] = dp[i - 1] + dp[i - 2]
        //int[] dp = new int[n + 1];
        int a = 1;
        int b = 1;
        for(int i = 2; i <= n; i++){
            // dp[i] = dp[i - 1] + dp[i - 2];
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}