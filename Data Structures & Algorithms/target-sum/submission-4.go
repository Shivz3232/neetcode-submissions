func findTargetSumWays(nums []int, target int) int {
    return dfs(0, 0, target, nums)
}

func dfs(curVal, i, target int, nums []int) int {
	if i >= len(nums) {
		if curVal == target {
			return 1
		} else {
			return 0
		}
	}

	return dfs(curVal + nums[i], i + 1, target, nums) +
			dfs(curVal - nums[i], i + 1, target, nums)
}
