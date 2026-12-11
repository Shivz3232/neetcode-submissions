func numDistinct(s string, t string) int {
    if len(s) < len(t) {
		return 0
	}

	return dfs(len(s) - 1, len(t) - 1, s, t)
}

func dfs(i, j int, s, t string) int {
	if j < 0 {
		return 1
	}

	if i < 0 {
		return 0
	}

	if (s[i] == t[j]) {
		return dfs(i - 1, j - 1, s, t) +
				dfs(i - 1, j, s, t)
	} else {
		return dfs(i - 1, j, s, t)
	}
}
