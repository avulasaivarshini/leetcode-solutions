import java.util.*;

class Solution {

    public List<String> removeInvalidParentheses(String s) {
        int leftRemove = 0;
        int rightRemove = 0;

        // Find how many '(' and ')' must be removed
        for (char c : s.toCharArray()) {
            if (c == '(') {
                leftRemove++;
            } else if (c == ')') {
                if (leftRemove > 0) {
                    leftRemove--;
                } else {
                    rightRemove++;
                }
            }
        }

        Set<String> result = new HashSet<>();

        dfs(s, 0, leftRemove, rightRemove, 0, "", result);

        return new ArrayList<>(result);
    }

    private void dfs(String s, int index,
                     int leftRemove, int rightRemove,
                     int open, String current,
                     Set<String> result) {

        // If we have processed the whole string
        if (index == s.length()) {

            if (leftRemove == 0 &&
                rightRemove == 0 &&
                open == 0) {

                result.add(current);
            }

            return;
        }

        char c = s.charAt(index);

        // OPTION 1: Remove current character
        if (c == '(' && leftRemove > 0) {
            dfs(s, index + 1,
                leftRemove - 1,
                rightRemove,
                open,
                current,
                result);
        }

        if (c == ')' && rightRemove > 0) {
            dfs(s, index + 1,
                leftRemove,
                rightRemove - 1,
                open,
                current,
                result);
        }

        // OPTION 2: Keep current character
        if (c != '(' && c != ')') {
            dfs(s, index + 1,
                leftRemove,
                rightRemove,
                open,
                current + c,
                result);
        }

        else if (c == '(') {
            dfs(s, index + 1,
                leftRemove,
                rightRemove,
                open + 1,
                current + c,
                result);
        }

        else if (c == ')' && open > 0) {
            dfs(s, index + 1,
                leftRemove,
                rightRemove,
                open - 1,
                current + c,
                result);
        }
    }
}