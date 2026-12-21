import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    private String s1;
    private String s2;
    private int n;
    private int m;
    private Map<Long, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        this.memo = new HashMap<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        long key = packState(i, j, diff);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            DigitRun run = parseValues(s1, i);
            for (int v : run.values) {
                if (dfs(run.nextIndex, j, diff + v)) {
                    ans = true;
                    break;
                }
            }
        } else if (j < m && Character.isDigit(s2.charAt(j))) {
            DigitRun run = parseValues(s2, j);
            for (int v : run.values) {
                if (dfs(i, run.nextIndex, diff - v)) {
                    ans = true;
                    break;
                }
            }
        } else if (diff < 0) {
            ans = i < n && dfs(i + 1, j, diff + 1);
        } else if (diff > 0) {
            ans = j < m && dfs(i, j + 1, diff - 1);
        } else {
            ans = i < n && j < m && s1.charAt(i) == s2.charAt(j) && dfs(i + 1, j + 1, 0);
        }

        memo.put(key, ans);
        return ans;
    }

    private DigitRun parseValues(String s, int start) {
        int end = start;
        while (end < s.length() && Character.isDigit(s.charAt(end))) {
            end++;
        }

        int len = end - start;
        @SuppressWarnings("unchecked")
        Set<Integer>[] dp = new HashSet[len + 1];
        for (int idx = 0; idx <= len; idx++) {
            dp[idx] = new HashSet<>();
        }
        dp[0].add(0);

        for (int idx = 0; idx < len; idx++) {
            int val = 0;
            for (int j = idx; j < len; j++) {
                val = val * 10 + (s.charAt(start + j) - '0');
                for (int prev : dp[idx]) {
                    dp[j + 1].add(prev + val);
                }
            }
        }

        return new DigitRun(end, dp[len]);
    }

    private long packState(int i, int j, int diff) {
        long shiftedDiff = (long) diff + 2000L;
        return (((long) i) << 32) | (((long) j) << 16) | (shiftedDiff & 0xFFFFL);
    }

    private static final class DigitRun {
        final int nextIndex;
        final Set<Integer> values;

        DigitRun(int nextIndex, Set<Integer> values) {
            this.nextIndex = nextIndex;
            this.values = values;
        }
    }
}