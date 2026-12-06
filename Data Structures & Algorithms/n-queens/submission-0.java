class Solution {
    public List<List<String>> solveNQueens(int n) {
        boolean[][] visited = new boolean[n][n];
        List<List<String>> ans = new ArrayList<>();
        List<String> board = new ArrayList<>();
        String str = "";
        for(int i = 0; i < n; i++)
            str += ".";
        for(int i = 0; i < n; i++)
            board.add(str);
        helper(board, ans, 0, 0, n);
        return ans;
    }

    public void helper(List<String> board, List<List<String>> res, int row, int col, int n) {
        if(n == 0){
            res.add(new ArrayList<>(board));
            return;
        }
        if(row < 0 || col < 0 || row >= board.size() || col >= board.size())
            return;
        if(row == board.size()-1 && col == board.size()){
            return;
        }
        
        if(row > 0){
            for(int i = row-1; i >= 0; i--){
                String str = board.get(i);
                if(str.charAt(col) == 'Q'){
                    helper(board, res, row, col+1, n);
                    return;
                }
            }
        }

        if(row > 0 && col > 0){
            for(int i = row-1, j = col-1; i >= 0 && j >= 0; i--, j--){
                String str = board.get(i);
                if(str.charAt(j) == 'Q'){
                    helper(board, res, row, col+1, n);
                    return;
                }
            }
        }

        if(row > 0 && col < board.size()-1){
            for(int i = row-1, j = col+1; i >= 0 && j < board.size(); i--, j++){
                String str = board.get(i);
                if(str.charAt(j) == 'Q'){
                    helper(board, res, row, col+1, n);
                    return;
                }
            }
        }
        String original = board.get(row);
        String str = "";
        for(int i = 0; i < board.size(); i++){
            if(i == col)
                str += "Q";
            else
                str += ".";
        }
        board.set(row, str);
        helper(board, res, row+1, 0, n-1);
        board.set(row, original);
        helper(board, res, row, col+1, n);
    }
}
