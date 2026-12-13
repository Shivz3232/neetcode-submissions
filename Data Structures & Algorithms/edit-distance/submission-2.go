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
		return len(word1) - i // Delete remaining
	}

	if i >= len(word1) {
		return len(word2) - j // Insert remaining
	}

	if seen[i][j] {
		return memo[i][j]
	}

	result := 0

	if word1[i] == word2[j] {
		result = dfs(i + 1, j + 1, word1, word2, memo, seen)
	} else {
		a := 1 + dfs(i + 1, j + 1, word1, word2, memo, seen) // Replace
		b := 1 + dfs(i + 1, j, word1, word2, memo, seen) // Delete
		c := 1 + dfs(i, j + 1, word1, word2, memo, seen) // Insert

		result = a
		
		if b < result {
			result = b
		}

		if c < result {
			result = c
		}
	}

	seen[i][j] = true
	memo[i][j] = result

	return result
}
