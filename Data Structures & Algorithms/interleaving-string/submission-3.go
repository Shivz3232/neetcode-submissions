func isInterleave(s1 string, s2 string, s3 string) bool {
    if len(s1) + len(s2) != len(s3) {
		return false;
	}

	memo := make([][]int, len(s1) + 1)
	for i := range len(s1) + 1 {
		memo[i] = make([]int, len(s2) + 1)
	}

	return dfs(0, 0, s1, s2, s3, memo);
}

func dfs(i, j int, s1, s2, s3 string, memo [][]int) bool {
	if i + j >= len(s3) {
		return true;
	}

	if memo[i][j] == 1 {
		return false
	} else if memo[i][j] == 2 {
		return true
	}

	result := false;

	if i < len(s1) && s1[i] == s3[i + j] {
		result = dfs(i + 1, j, s1, s2, s3, memo);
	}

	if !result && j < len(s2) && s2[j] == s3[i + j] {
		result = dfs(i, j + 1, s1, s2, s3, memo);
	}

	if result {
		memo[i][j] = 2
	} else {
		memo[i][j] = 1
	}

	return result;
}
