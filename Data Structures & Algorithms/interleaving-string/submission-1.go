func isInterleave(s1 string, s2 string, s3 string) bool {
    if len(s1) + len(s2) != len(s3) {
		return false;
	}

	return dfs(0, 0, 0, s1, s2, s3);
}

func dfs(i, j, k int, s1, s2, s3 string) bool {
	if k >= len(s3) {
		return true;
	}

	result := false;

	if i < len(s1) && s1[i] == s3[k] {
		result = dfs(i + 1, j, k + 1, s1, s2, s3);
	}

	if !result && j < len(s2) && s2[j] == s3[k] {
		result = dfs(i, j + 1, k + 1, s1, s2, s3);
	}

	return result;
}
