class Solution {
    public boolean isMatch(String s, String p) {
        return dfs(0, 0, s, p);
    }

    private boolean dfs(int i, int j, String s, String p) {
        if (j >= p.length()) return i >= s.length();

        Block b = new Block(j, p);

        if (i >= s.length()) {
            if (b.asterisk) return dfs(i, j + 2, s, p);
            else return false;
        }

        if (b.match(s.charAt(i))) {
            if (b.asterisk) {
                return dfs(i + 1, j, s, p)
                        || dfs(i + 1, j + 2, s, p) // Match once
                        || dfs(i, j + 2, s, p); // Match zero times
            } else {
                return dfs(i + 1, j + 1, s, p);
            }
        } else {
            if (b.asterisk) {
                return dfs(i, j + 2, s, p);
            } else {
                return false;
            }
        }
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
