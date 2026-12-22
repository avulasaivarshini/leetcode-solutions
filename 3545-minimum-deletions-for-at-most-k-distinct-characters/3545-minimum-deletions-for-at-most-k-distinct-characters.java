
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count character frequencies
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Sort frequencies
        Arrays.sort(freq);

        int ans = 0;

        // Remove the smallest frequencies
        for (int i = 0; i < 26 - k; i++) {
            ans += freq[i];
        }

        return ans;
    }
}
