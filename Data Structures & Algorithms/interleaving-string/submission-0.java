class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) return false;

        return dfs(0, 0, 0, s1, s2, s3);
    }

    private boolean dfs(int i, int j, int k, String s1, String s2, String s3) {
        if (k >= s3.length()) return true;

        char c = s3.charAt(k);

        boolean result = false;
        if (i < s1.length() && c == s1.charAt(i)) {
            result = dfs(i + 1, j, k + 1, s1, s2, s3);
        }

        if (j < s2.length() && c == s2.charAt(j)) {
            result = dfs(i, j + 1, k + 1, s1, s2, s3);
        }

        return result;
    }
}
