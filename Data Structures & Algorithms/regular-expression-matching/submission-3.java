class Solution {
    public boolean isMatch(String s, String p) {
        return dfs(0, 0, s, p);
    }

    private boolean dfs(int i, int j, String s, String p) {
        if (i >= s.length()) {
            if (j >= p.length()) {
                return true;
            } else {
                return j == p.length() - 2 && p.charAt(j + 1) == '*';
            }
        }

        if (j >= p.length()) return false;

        char x = s.charAt(i);
        char y = p.charAt(j);

        switch(y) {
            case '.':
                return dfs(i + 1, j + 1, s, p);
            case '*':
                if (j == 0) return false;

                char z = p.charAt(j - 1);

                if (z == '.' || x == z) {
                    return dfs(i + 1, j, s, p)
                            || dfs(i + 1, j + 1, s, p);
                } else {
                    return dfs(i, j + 1, s, p);
                }
            default:
                boolean lookAhead = j < p.length() - 2 && p.charAt(j + 1) == '*';
                
                if (x == y) {
                    return dfs(i + 1, j + 1, s, p)
                            || (lookAhead && dfs(i, j + 1, s, p));
                } else {
                    return lookAhead && dfs(i, j + 1, s, p);
                }
        }
    }
}
