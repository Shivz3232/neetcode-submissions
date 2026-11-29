class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int max = 0;
        int min = 0;

        for (int n : nums) {
            max += n;
            min -= n;
        }

        if (target < min || target > max) return 0;

        int n = nums.length;
        int range = max + min * -1 + 1;

        int[][] memo = new int[range][n];
        boolean[][] seen = new boolean[range][n];

        return dfs(0, 0, target, nums, memo, seen, min, max);
    }

    private int dfs(int curVal, int i, int target, int[] nums, int[][] memo, boolean[][] seen, int min, int max) {
        if (i >= nums.length) {
            if (curVal == target) return 1;
            else return 0;
        }

        if (target < 0 && curVal < min) return 0;
        else if (target > 0 && curVal > max) return 0; 

        int x = curVal + min * -1; // Center correction

        if (seen[x][i]) return memo[x][i];

        memo[x][i] = dfs(curVal + nums[i], i + 1, target, nums, memo, seen, min, max)
                    + dfs(curVal - nums[i], i + 1, target, nums, memo, seen, min, max);

        seen[x][i] = true;

        return memo[x][i];
    }
}
