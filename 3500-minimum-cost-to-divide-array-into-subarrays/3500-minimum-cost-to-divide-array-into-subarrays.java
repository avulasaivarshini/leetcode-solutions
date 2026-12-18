
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNum = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNum[i + 1] = prefixNum[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {
                long current = prefixNum[j + 1]
                        * (prefixCost[j + 1] - prefixCost[i])
                        + (long) k * (prefixCost[n] - prefixCost[i])
                        + dp[j + 1];

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[0];
    }
}
