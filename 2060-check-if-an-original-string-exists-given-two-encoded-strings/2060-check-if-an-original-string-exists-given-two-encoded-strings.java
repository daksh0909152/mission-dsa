
import java.util.*;

class Solution {
    Map<String, Boolean> memo = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {

        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        boolean ans = false;

        // Read numbers from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length()
                    && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Read numbers from s2
        if (!ans && j < s2.length()
                && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length()
                    && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Match characters
        if (!ans && diff > 0
                && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            ans = dfs(s1, s2, i, j + 1, diff - 1);
        }

        if (!ans && diff < 0
                && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            ans = dfs(s1, s2, i + 1, j, diff + 1);
        }

        // Match both literal characters
        if (!ans && diff == 0
                && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            ans = dfs(s1, s2, i + 1, j + 1, 0);
        }

        memo.put(key, ans);
        return ans;
    }
}
