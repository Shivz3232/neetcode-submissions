func minDistance(word1 string, word2 string) int {
	n := len(word1)
	m := len(word2)

    memo := make([][]int, n)
	seen := make([][]bool, n)
	for i := range n {
		memo[i] = make([]int, m)
		seen[i] = make([]bool, m)
	}

	return dfs(0, 0, word1, word2, memo, seen)
}

func dfs(i, j int, word1, word2 string, memo [][]int, seen [][]bool) int {
	if j >= len(word2) {
		return len(word1) - i
	}

	if i >= len(word1) {
		return len(word2) - j
	}

	if seen[i][j] {
		return memo[i][j]
	}

	result := 0

	if word1[i] == word2[j] {
		result = dfs(i + 1, j + 1, word1, word2, memo, seen)
	} else {
		a := 1 + dfs(i + 1, j + 1, word1, word2, memo, seen)
		b := 1 + dfs(i + 1, j, word1, word2, memo, seen)

		if a < b {
			result = a
		} else {
			result = b
		}
	}

	seen[i][j] = true
	memo[i][j] = result

	return result
}
