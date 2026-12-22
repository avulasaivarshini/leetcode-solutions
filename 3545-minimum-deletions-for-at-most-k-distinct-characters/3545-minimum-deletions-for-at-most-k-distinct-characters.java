import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        int toRemove = distinct - k;
        if (toRemove <= 0) {
            return 0;
        }

        int deletions = 0;
        for (int f : freq) {
            if (f > 0 && toRemove > 0) {
                deletions += f;
                toRemove--;
            }
        }

        return deletions;
    }
}