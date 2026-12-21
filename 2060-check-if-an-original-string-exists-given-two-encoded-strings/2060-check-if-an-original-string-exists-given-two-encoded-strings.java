class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // diff ranges from -999 to +999, so offset by 1000 -> [0, 2000]
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2001];
        return dfs(0, 0, 0, s1, s2, memo);
    }

    private boolean dfs(int i, int j, int diff, String s1, String s2, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        // Base case: both strings reached the end
        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: s1[i] is a digit -> try all valid 1 to 3 digit numbers
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < Math.min(i + 3, n) && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 2: s2[j] is a digit -> try all valid 1 to 3 digit numbers
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < Math.min(j + 3, m) && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 3: Neither current character is a digit
        // Subcase 3a: s1 has excess wildcard length to absorb s2[j]
        if (diff > 0 && j < m) {
            return memo[i][j][diff + 1000] = dfs(i, j + 1, diff - 1, s1, s2, memo);
        }

        // Subcase 3b: s2 has excess wildcard length to absorb s1[i]
        if (diff < 0 && i < n) {
            return memo[i][j][diff + 1000] = dfs(i + 1, j, diff + 1, s1, s2, memo);
        }

        // Subcase 3c: No excess wildcard length; characters must match literally
        if (diff == 0 && i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
            return memo[i][j][diff + 1000] = dfs(i + 1, j + 1, 0, s1, s2, memo);
        }

        return memo[i][j][diff + 1000] = false;
    }
}
