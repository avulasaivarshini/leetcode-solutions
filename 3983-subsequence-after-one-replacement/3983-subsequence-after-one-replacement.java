class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        int[] pref = new int[n];
        java.util.Arrays.fill(pref, -1);
        int idx = 0;
        for (int i = 0; i < n; i++) {
            while (idx < m && t.charAt(idx) != s.charAt(i)) {
                idx++;
            }
            if (idx == m) break;
            pref[i] = idx;
            idx++;
        }

        // Zero replacements needed if s is already a subsequence of t
        if (pref[n - 1] != -1) {
            return true;
        }

        int[] suff = new int[n];
        java.util.Arrays.fill(suff, -1);
        idx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (idx >= 0 && t.charAt(idx) != s.charAt(i)) {
                idx--;
            }
            if (idx < 0) break;
            suff[i] = idx;
            idx--;
        }

        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];

            if ((i > 0 && left == -1) || (i < n - 1 && right == -1)) {
                continue;
            }
            if (left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}