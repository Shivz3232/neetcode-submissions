func isInterleave(s1 string, s2 string, s3 string) bool {
    if len(s1) + len(s2) != len(s3) {
		return false;
	}

	i := 0
	j := 0
	k := 0

	for k < len(s3) {
		if i < len(s1) && s1[i] == s3[k] {
			i += 1
		} else if j < len(s2) && s2[j] == s3[k] {
			j += 1
		} else {
			break
		}

		k += 1
	}

	return k == len(s3)
}
