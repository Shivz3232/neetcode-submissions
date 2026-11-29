class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return dfs(0, 0, target, nums);
    }

    private int dfs(int curVal, int i, int target, int[] nums) {
        if (i == nums.length) {
            if (curVal == target) return 1;
            else return 0;
        }

        return dfs(curVal + nums[i], i + 1, target, nums)
                + dfs(curVal - nums[i], i + 1, target, nums);
    }
}
