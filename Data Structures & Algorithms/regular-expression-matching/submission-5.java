class Solution {
    public boolean isMatch(String s, String p) {
        int[][] memo = new int[s.length()][p.length()];

        return dfs(0, 0, s, p, memo);
    }

    private boolean dfs(int i, int j, String s, String p, int[][] memo) {
        if (j >= p.length()) return i >= s.length();

        Block b = new Block(j, p);

        if (i >= s.length()) {
            if (b.asterisk) return dfs(i, j + 2, s, p, memo);
            else return false;
        }

        if (memo[i][j] != 0) return memo[i][j] == 1;

        boolean result = false;

        if (b.match(s.charAt(i))) {
            if (b.asterisk) {
                result = dfs(i + 1, j, s, p, memo)
                        || dfs(i + 1, j + 2, s, p, memo) // Match once
                        || dfs(i, j + 2, s, p, memo); // Match zero times
            } else {
                result = dfs(i + 1, j + 1, s, p, memo);
            }
        } else {
            if (b.asterisk) {
                result = dfs(i, j + 2, s, p, memo);
            }
        }

        if (result) memo[i][j] = 1;
        else memo[i][j] = 2;

        return result;
    }

    private class Block {
        private final int i;
        private final char c;

        public final boolean asterisk;

        public Block(int i, String p) {
            char c = p.charAt(i);

            if (c == '*') {
                throw new IllegalArgumentException();
            }

            this.i = i;
            this.c = c;

            if (i <= p.length() - 2 && p.charAt(i + 1) == '*') {
                this.asterisk = true;
            } else {
                this.asterisk = false;
            }
        }

        public boolean match(char o) {
            if (c == '.') return true;
            else return c == o;
        }
    }
}
