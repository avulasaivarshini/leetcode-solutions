class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] rev = new int[m][n];

        // Copy grid upside-down to reuse the same upright pyramid counter
        for (int r = 0; r < m; r++) {
            rev[r] = grid[m - 1 - r].clone();
        }

        return countUpright(grid) + countUpright(rev);
    }

    private int countUpright(int[][] g) {
        int m = g.length, n = g[0].length;
        int total = 0;

        // Scan bottom-up; g[r][c] stores max pyramid height with apex at (r, c)
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 1; c < n - 1; c++) {
                if (g[r][c] == 1 && g[r + 1][c] > 0) {
                    g[r][c] = 1 + Math.min(
                        g[r + 1][c],
                        Math.min(g[r + 1][c - 1], g[r + 1][c + 1])
                    );
                    total += g[r][c] - 1;
                }
            }
        }

        return total;
    }
}