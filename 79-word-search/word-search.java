class Solution {
    int row ;
    int col ;

    public boolean backtrac(int i, int j, int count, String word, char[][] board){
        if(i<0 || i>=row || j<0 || j>=col || board[i][j] != word.charAt(count))
            return false;
        
        if(count == word.length()-1)
            return true;

        char c = board[i][j];
        board[i][j] = '#';
        
        boolean found = backtrac(i+1, j, count+1, word, board) ||
        backtrac(i-1, j, count+1, word, board) ||
        backtrac(i, j+1, count+1, word, board) ||
        backtrac(i, j-1, count+1, word, board) ;

        board[i][j] = c;

        return found;
    } 
    public boolean exist(char[][] board, String word) {
        row = board.length;
        col = board[0].length;
        for(int i = 0; i<row; i++){
            for(int j = 0; j<col; j++){
                if (board[i][j] == word.charAt(0)) {
                    if (backtrac(i, j, 0, word, board))
                        return true;
                }
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna