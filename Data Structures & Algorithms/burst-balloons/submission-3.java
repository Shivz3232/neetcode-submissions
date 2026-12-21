class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;

        int[] myNums = new int[n + 2];
        myNums[0] = 1;
        myNums[n + 1] = 1;
        for (int i = 0; i < n; i++) myNums[i + 1] = nums[i];

        return dfs(1, n, myNums);
    }

    private int dfs(int l, int r, int[] nums) {
        if (r < l) return 0;

        int result = 0;
        for (int i = l; i <= r; i++) {
            int val = nums[l - 1] * nums[i] * nums[r + 1]
                        + dfs(l, i - 1, nums)
                        + dfs(i + 1, r, nums);

            if (val > result) result = val;
        }

        return result;
    }
}
