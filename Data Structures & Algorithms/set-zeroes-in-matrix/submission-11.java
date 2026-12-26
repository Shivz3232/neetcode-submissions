class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        boolean ccr = false;
        boolean ccc = false;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix[i][j] == 0) {
                    matrix[0][j] = -1;
                    matrix[i][0] = -1;

                    if (i == 0) ccr = true;
                    if (j == 0) ccc = true;
                }
            }
        }

        for (int i = 1; i < m; i++) {
            if (matrix[0][i] == -1) {
                for (int j = 0; j < n; j++) matrix[j][i] = 0;
            }
        }

        for (int i = 1; i < n; i++) {
            if (matrix[i][0] == -1) {
                for (int j = 0; j < m; j++) matrix[i][j] = 0;
            }
        }

        if (ccr) {
            for (int i = 0; i < m; i++) matrix[0][i] = 0;
        }

        if (ccc) {
            for (int i = 0; i < n; i++) matrix[i][0] = 0;
        }
    }
}
