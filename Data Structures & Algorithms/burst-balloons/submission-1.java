class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;

        List<List<Integer>> permutations = new ArrayList<>();

        permute(n, new ArrayList<>(), new boolean[n], permutations);

        int result = 0;
        for (List<Integer> permutation : permutations) {
            int score = findScore(permutation, nums);

            if (score > result) result = score;
        }

        return result;
    }

    private int findScore(List<Integer> permutation, int[] nums) {
        int n = nums.length;

        if (permutation.size() != n) {
            throw new IllegalArgumentException();
        }

        boolean[] seen = new boolean[n];

        int result = 0;
        for (int j = 0; j < n; j++) {
            int i = permutation.get(j);

            result += findScoreAux(i, nums, seen, -1) * nums[i] * findScoreAux(i, nums, seen, 1);

            seen[i] = true;
        }

        return result;
    }

    private int findScoreAux(int i, int[] nums, boolean[] seen, int dir) {
        i += dir;
        while (i >= 0 && i < nums.length) {
            if (!seen[i]) return nums[i];

            i += dir;
        }

        return 1;
    }

    private void permute(int n, List<Integer> permutation, boolean[] seen, List<List<Integer>> permutations) {
        if (permutation.size() == n) {
            permutations.add(new ArrayList<>(permutation));
            return;
        }

        for (int i = 0; i < n; i++) {
            if (seen[i]) continue;

            seen[i] = true;
            permutation.add(i);

            permute(n, permutation, seen, permutations);

            seen[i] = false;
            permutation.remove(permutation.size() - 1);
        }
    }
}
