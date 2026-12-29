import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int size = 1 << n;
        long[] dp = new long[size];
        Arrays.fill(dp, -1L);
        dp[0] = 0L;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1L) continue;

            long pos = Integer.bitCount(mask) + 1L;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                if ((mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | (1 << v);
                    long candidate = dp[mask] + (long) score[v] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return (int) dp[size - 1];
    }
}