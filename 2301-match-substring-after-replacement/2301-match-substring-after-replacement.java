
class Solution {

    boolean[][] graph = new boolean[128][128];

    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        // Build directed graph
        for (char[] map : mappings) {
            graph[map[0]][map[1]] = true;
        }

        // Check every possible window
        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean match = true;

            for (int j = 0; j < sub.length(); j++) {

                char from = sub.charAt(j);
                char to = s.charAt(i + j);

                if (!canReplace(from, to)) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }

    boolean canReplace(char from, char to) {

        if (from == to) {
            return true;
        }

        boolean[] visited = new boolean[128];

        return dfs(from, to, visited);
    }

    boolean dfs(int node, int target, boolean[] visited) {

        if (node == target) {
            return true;
        }

        visited[node] = true;

        for (int i = 0; i < 128; i++) {

            if (graph[node][i] && !visited[i]) {

                if (dfs(i, target, visited)) {
                    return true;
                }
            }
        }

        return false;
    }
}
