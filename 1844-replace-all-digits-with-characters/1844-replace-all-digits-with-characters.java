
class Solution {
    public String replaceDigits(String s) {

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            if (i % 2 == 0) {
                ans.append(s.charAt(i));
            }
            else {
                char ch = (char)(s.charAt(i - 1) + (s.charAt(i) - '0'));
                ans.append(ch);
            }
        }

        return ans.toString();
    }
}
