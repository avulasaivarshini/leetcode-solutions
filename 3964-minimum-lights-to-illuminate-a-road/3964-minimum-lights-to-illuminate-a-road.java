class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Record existing bulb coverage using a difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Compute prefix sum to know which positions are lit
        int[] lit = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            lit[i] = running;
        }

        // 3. Greedily place new bulbs (range 3) at unlit positions
        int added = 0;
        int i = 0;
        while (i < n) {
            if (lit[i] == 0) {
                added++;
                i += 3; // covers i, i+1, and i+2
            } else {
                i++;
            }
        }

        return added;
    }
}