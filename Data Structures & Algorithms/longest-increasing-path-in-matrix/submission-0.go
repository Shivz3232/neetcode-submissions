func longestIncreasingPath(matrix [][]int) int {
    n := len(matrix)
	m := len(matrix[0])

	visited := make([][]bool, n)
	for i := range n {
		visited[i] = make([]bool, m)
	}

	result := 1

	for i := range n {
		for j := range m {
			temp := dfs(-1, i, j, matrix, visited)

			if temp > result {
				result = temp
			}
		}
	}

	return result
}

func dfs(prev, i, j int, matrix [][]int, visited [][]bool) int {
	if i < 0 || j < 0 || i >= len(matrix) || j >= len(matrix[0]) {
		return 0
	}

	if matrix[i][j] <= prev {
		return 0
	}

	result := 1

	visited[i][j] = true

	directions := [][]int{{0, 1}, {1, 0}, {0, -1}, {-1, 0}}

	for _, direction := range directions {
		temp := 1 + dfs(matrix[i][j], i + direction[0], j + direction[1], matrix, visited)

		if temp > result {
			result = temp
		}
	}

	visited[i][j] = false

	return result
}
