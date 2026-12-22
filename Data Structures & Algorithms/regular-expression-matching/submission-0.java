class Solution {
    public boolean isMatch(String s, String p) {
        int[][] memo = new int[s.length()][p.length()];

        return dfs(0, 0, s, p, memo);
    }

    private boolean dfs(int i, int j, String s, String p, int[][] memo) {
        if (i >= s.length()) {
            return j >= p.length();
        }

        if (j >= p.length()) return false;

        if (memo[i][j] != 0) return memo[i][j] == 1;

        char x = s.charAt(i);
        char y = p.charAt(j);

        boolean result = false;

        switch(y) {
            case '.':
                result = dfs(i + 1, j + 1, s, p, memo);

                break;
            case '*':
                result = dfs(i + 1, j + 1, s, p, memo)
                        || dfs(i + 1, j, s, p, memo);

                break;
            default:
                if (x == y) {
                    result = dfs(i + 1, j + 1, s, p, memo);
                }
        }

        if (result) {
            memo[i][j] = 1;
        } else {
            memo[i][j] = 2;
        }

        return result;
    }
}
