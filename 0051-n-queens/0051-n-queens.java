class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();

        char[][] board = new char[n][n];

        // Initialize board
        for(int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        helper(board, 0, ans);
        return ans;
    }
    public void helper(char[][] board, int row, List<List<String>> ans) {
        if(row == board.length){
            List<String> list = new ArrayList<>();
            for(int i = 0; i < board.length; i++){
                list.add(new String(board[i]));
            }
            ans.add(list);
            return;
        }
        for(int j=0; j < board.length; j++){
            if(isSafe(board, row , j)){
                board[row][j] = 'Q';
                helper(board, row+1, ans);
                board[row][j] = '.';
            }
        }
    }
    public boolean isSafe(char board[][], int row, int col){
        //vertical up
        for(int i=row-1; i>=0; i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        //diagonally left up
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        //diagonally right up
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }
}