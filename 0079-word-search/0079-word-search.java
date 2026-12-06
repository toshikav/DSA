class Solution {
    public boolean exist(char[][] board, String word) {
        int row = board.length;
        int col = board[0].length;
        boolean visited[][] = new boolean[row][col];
        boolean ans = false;

        for (int i=0; i<row; i++){
            for (int j=0; j<col; j++){
                if (board[i][j] == word.charAt(0)){
                    ans = backtrack(board, word, visited, i, j, 0);
                    if (ans){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    private boolean backtrack(char board[][], String word, boolean visited[][], int i, int j, int idx){
        if (idx == word.length()){
            return true;
        }

        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || visited[i][j] ||                        board[i][j] != word.charAt(idx)){
            return false;
        }
        visited[i][j] = true;

        if (backtrack(board, word, visited, i+1, j, idx+1) || backtrack(board, word, visited, i-1, j, idx+1) ||
        backtrack(board, word, visited, i, j+1, idx+1) || backtrack(board, word, visited, i, j-1, idx+1)){
            return true;
        }
        visited[i][j] = false;
        return false;
    }
}