func numDistinct(s string, t string) int {
    if len(s) < len(t) {
		return 0
	}

	memo := make([][]int, len(s))
	seen := make([][]bool, len(s))
	for i := range len(s) {
		memo[i] = make([]int, len(t))
		seen[i] = make([]bool, len(t))
	}

	return dfs(len(s) - 1, len(t) - 1, s, t, memo, seen)
}

func dfs(i, j int, s, t string, memo [][]int, seen [][]bool) int {
	if j < 0 {
		return 1
	}

	if i < 0 {
		return 0
	}

	if seen[i][j] {
		return memo[i][j]
	}

	result := 0
	if s[i] == t[j] {
		result = dfs(i - 1, j - 1, s, t, memo, seen) +
					dfs(i - 1, j, s, t, memo, seen)
	} else {
		result = dfs(i - 1, j, s, t, memo, seen)
	}

	memo[i][j] = result
	seen[i][j] = true

	return result
}
