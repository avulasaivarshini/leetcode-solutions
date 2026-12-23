import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            long leftChoices = i - lastSeen[c];
            long rightChoices = n - i;
            ans += leftChoices * rightChoices;
            lastSeen[c] = i;
        }
        return ans;
    }
}