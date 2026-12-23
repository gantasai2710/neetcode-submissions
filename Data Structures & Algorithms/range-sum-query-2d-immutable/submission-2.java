class NumMatrix {
    private int[][] pre_sum;

    public NumMatrix(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        pre_sum = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            pre_sum[i][0] = matrix[i][0];
            for (int j = 1; j < cols; j++) {
                pre_sum[i][j] = matrix[i][j] + pre_sum[i][j - 1];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int ans = 0;
        for (int i = row1; i <= row2; i++) {
            if(col1 == 0){
                ans += pre_sum[i][col2];
            }else{
                ans += pre_sum[i][col2] - pre_sum[i][col1 - 1];
            }
        }
        return ans;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */