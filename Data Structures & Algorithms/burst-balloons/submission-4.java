class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;

        int[] myNums = new int[n + 2];
        myNums[0] = 1;
        myNums[n + 1] = 1;
        for (int i = 0; i < n; i++) myNums[i + 1] = nums[i];

        return dfs(1, n, myNums, new int[n][n]);
    }

    private int dfs(int l, int r, int[] nums, int[][] memo) {
        if (r < l) return 0;

        if (memo[l - 1][r - 1] != 0) return memo[l - 1][r - 1];

        int result = 0;
        for (int i = l; i <= r; i++) {
            int val = nums[l - 1] * nums[i] * nums[r + 1]
                        + dfs(l, i - 1, nums, memo)
                        + dfs(i + 1, r, nums, memo);

            if (val > result) result = val;
        }

        memo[l - 1][r - 1] = result;

        return result;
    }
}
