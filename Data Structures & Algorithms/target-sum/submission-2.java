class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int[][] memo = new int[2001][nums.length];
        boolean[][] seen = new boolean[2001][nums.length];
        
        return dfs(0, 0, target, nums, memo, seen);
    }

    private int dfs(int curVal, int i, int target, int[] nums, int[][] memo, boolean[][] seen) {
        if (i >= nums.length) {
            if (curVal == target) return 1;
            else return 0;
        }

        int x = curVal + 1000;

        if (seen[x][i]) return memo[x][i];

        memo[x][i] = dfs(curVal + nums[i], i + 1, target, nums, memo, seen)
                + dfs(curVal - nums[i], i + 1, target, nums, memo, seen);

        seen[x][i] = true;

        return memo[x][i];
    }
}
