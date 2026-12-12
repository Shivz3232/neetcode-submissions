func minDistance(word1 string, word2 string) int {
    return dfs(0, 0, word1, word2)
}

func dfs(i, j int, word1, word2 string) int {
	if j >= len(word2) {
		return len(word1) - i // Delete the rest. i is guaranteed to be >= j
	}

	if i >= len(word1) {
		return len(word2) - j // Insert the remaining characters
	} else if word1[i] == word2[j] {
		return dfs(i + 1, j + 1, word1, word2)
	} else {
		a := 1 + dfs(i + 1, j + 1, word1, word2) // Replace
		b := 1 + dfs(i + 1, j, word1, word2) // Delete

		if a < b {
			return a
		} else {
			return b
		}
	}
}
