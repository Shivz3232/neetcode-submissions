func longestIncreasingPath(matrix [][]int) int {
    n := len(matrix)
	m := len(matrix[0])

	visited := make([][]bool, n)
	memo := make([][]int, n)
	for i := range n {
		visited[i] = make([]bool, m)
		memo[i] = make([]int, m)
	}

	result := 1

	for i := range n {
		for j := range m {
			if memo[i][j] > 0 {
				continue
			}

			temp := dfs(-1, i, j, matrix, memo, visited)

			if temp > result {
				result = temp
			}
		}
	}

	return result
}

func dfs(prev, i, j int, matrix, memo [][]int, visited [][]bool) int {
	if i < 0 || j < 0 || i >= len(matrix) || j >= len(matrix[0]) {
		return 0
	}

	if visited[i][j] {
		return 0
	}

	if matrix[i][j] <= prev {
		return 0
	}

	if memo[i][j] > 0 {
		return memo[i][j]
	}

	visited[i][j] = true

	result := 0

	moves := [][]int{{0, 1}, {1, 0}, {0, -1}, {-1, 0}}
	for _, move := range moves {
		temp := 1 + dfs(matrix[i][j], i + move[0], j + move[1], matrix, memo, visited)

		if temp > result {
			result = temp
		}
	}

	memo[i][j] = result

	visited[i][j] = false

	return result
}
