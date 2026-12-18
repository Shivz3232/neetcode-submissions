class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;

        Integer[] indeces = new Integer[n];
        for (int i = 0; i < n; i++) {
            indeces[i] = i;
        }

        Arrays.sort(indeces, (a, b) -> Integer.compare(nums[a], nums[b]));

        boolean[] popped = new boolean[n];

        int result = 0;
        for (int j = 0; j < n; j++) {
            int i = indeces[j];

            popped[i] = true;

            result += find(i, nums, popped, -1) * nums[i] * find(i, nums, popped, 1);
        }

        return result;
    }

    private int find(int i, int[] nums, boolean[] popped, int dir) {
        if (i < 0 || i >= nums.length) {
            throw new IllegalArgumentException();
        }

        i += dir;
        while (i >= 0 && i < nums.length) {
            if (!popped[i]) return nums[i];

            i += dir;
        }

        return 1;
    }
}
