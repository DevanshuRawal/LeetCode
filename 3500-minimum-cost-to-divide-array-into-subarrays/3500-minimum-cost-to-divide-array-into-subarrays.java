class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        // Dynamic Programming
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {

                long currentCost = dp[j]
                        + prefixNums[i] * (prefixCost[i] - prefixCost[j])
                        + (long) k * (prefixCost[n] - prefixCost[j]);

                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[n];
    }
}