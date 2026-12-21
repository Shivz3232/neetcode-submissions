class Solution {
    public int maxCoins(int[] nums) {
        Set<Integer> availableIndeces = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            availableIndeces.add(i);
        }

        return dfs(nums, availableIndeces);
    }

    private int dfs(int[] nums, Set<Integer> availableIndeces) {
        if (availableIndeces.isEmpty()) return 0;

        Set<Integer> cpy = new HashSet<>(availableIndeces);

        int result = 0;
        for (int k : availableIndeces) {
            // burst kth balloon
            cpy.remove(k);
            int value = find(k, nums, cpy, -1) * nums[k] * find(k, nums, cpy, 1);

            int temp = value + dfs(nums, cpy);

            if (temp > result) {
                result = temp;
            }

            // Restore kth balloon
            cpy.add(k);
        }

        return result;
    }

    private int find(int i, int[] nums, Set<Integer> seen, int dir) {
        i += dir;
        while (i >= 0 && i < nums.length) {
            if (!seen.contains(i)) return nums[i];

            i += dir;
        }

        return 1;
    }
}
