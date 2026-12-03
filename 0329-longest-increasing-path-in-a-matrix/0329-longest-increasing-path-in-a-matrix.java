class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int longestPath = 0;
        int row= matrix.length;
        int col = matrix[0].length;
        int temp[][] = new int[row][col];

        for (int i=0; i<row; i++){
            for (int j=0; j<col; j++){
                int l = longestPath(i, j, matrix, temp);

                longestPath = Math.max(l, longestPath);
            }
        }
        return longestPath;
    }
    public int longestPath(int i, int j, int matrix[][], int temp[][]){
        int maxL = 0;
        int val = matrix[i][j];
        if (temp[i][j] != 0){
            return temp[i][j];
        }
        
        //down
        if (i+1 < matrix.length && matrix[i+1][j] > val){
            maxL = Math.max(maxL, longestPath(i+1, j, matrix, temp));
        }

        //up
        if (i-1 >= 0 && matrix[i-1][j] > val){
            maxL = Math.max(maxL, longestPath(i-1, j, matrix, temp));
        }

        //right
        if (j+1 < matrix[0].length && matrix[i][j+1] > val){
            maxL = Math.max(maxL, longestPath(i, j+1, matrix, temp));
        }

        //left
        if (j-1 >= 0 && matrix[i][j-1] > val){
            maxL = Math.max(maxL, longestPath(i, j-1, matrix, temp));
        }

        temp[i][j] = 1 + maxL;
        return temp[i][j];
    }
}