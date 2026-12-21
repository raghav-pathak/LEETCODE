class Solution {
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        Boolean[][][] memo = new Boolean[n1 + 1][n2 + 1][OFFSET * 2 + 1];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        int dIdx = diff + OFFSET;
        if (memo[i][j][dIdx] != null) {
            return memo[i][j][dIdx];
        }

        boolean ans = false;

        // 1. Expand a digit run in s1 when s2 is not ahead (or equal)
        if (i < n1 && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    ans = true;
                    break;
                }
            }
        }

        // 2. Expand a digit run in s2 when s1 is not ahead (or equal)
        if (!ans && j < n2 && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    ans = true;
                    break;
                }
            }
        }

        // 3. Match two letters when aligned
        if (!ans && diff == 0 && i < n1 && j < n2
                && !Character.isDigit(s1.charAt(i)) && !Character.isDigit(s2.charAt(j))) {
            if (s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }

        // 4. Consume a letter in s2 using s1's surplus wildcard length
        if (!ans && diff > 0 && j < n2 && !Character.isDigit(s2.charAt(j))) {
            ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
        }

        // 5. Consume a letter in s1 using s2's surplus wildcard length
        if (!ans && diff < 0 && i < n1 && !Character.isDigit(s1.charAt(i))) {
            ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
        }

        return memo[i][j][dIdx] = ans;
    }
}