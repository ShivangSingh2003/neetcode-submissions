class Solution {
    public boolean exist(char[][] board, String word) {
        boolean[][] visited = new boolean[board.length][board[0].length];
        boolean result = false;
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                result = helper(board, visited, word, 0, i, j);
                if(result) 
                    return true;
            }
        }
        return false;
    }

    public boolean helper(char[][] board, boolean[][] visited, String word, int pos, int row, int col){
        if(pos == word.length())
            return true;
        if(row >= board.length || col >= board[0].length || row < 0 || col < 0)
            return false;
        
        boolean left = false;
        boolean right = false; 
        boolean up = false; 
        boolean down = false;

        if(board[row][col] == word.charAt(pos)){
            if(!visited[row][col]){
                visited[row][col] = true;
                left = helper(board, visited, word, pos+1, row, col-1);
                right = helper(board, visited, word, pos+1, row, col+1);
                up = helper(board, visited, word, pos+1, row-1, col);
                down = helper(board, visited, word, pos+1, row+1, col);
                visited[row][col] = false;
            }
        }

        return left || right || up || down;
    }
}
