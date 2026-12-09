func myAbs(x int) int {
	if x < 0 {
		return -x
	}

	return x
}

func findTargetSumWays(nums []int, target int) int {
	dim := myAbs(target) * 2 + 1
	memo := make([][]int, dim)
	seen := make([][]bool, dim)
	for i := range dim {
		memo[i] = make([]int, len(nums))
		seen[i] = make([]bool, len(nums))
	}

    return dfs(0, 0, target, nums, memo, seen)
}

func dfs(curVal, i, target int, nums []int, memo [][]int, seen [][]bool) int {
	if i >= len(nums) {
		if curVal == target {
			return 1
		} else {
			return 0
		}
	}

	x := curVal + myAbs(target);

	if seen[x][i] {
		return memo[x][i]
	}

	result := dfs(curVal + nums[i], i + 1, target, nums, memo, seen) +
			dfs(curVal - nums[i], i + 1, target, nums, memo, seen)

	seen[x][i] = true
	memo[x][i] = result

	return result
}
