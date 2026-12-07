class Solution {
    public int numIslands(char[][] grid) {
        int rowLen = grid[0].length;
        int colLen = grid.length;
        boolean[][] visited = new boolean[colLen][rowLen];
        int counter = 0;
        for(int i = 0; i < colLen; i++){
            for(int j = 0; j < rowLen; j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    counter++;
                    bfs(grid, visited, new int[]{i,j});
                }
            }
        }
        return counter;
    }

    public void bfs(char[][] grid, boolean[][] visited, int[] start){
        int rowLen = grid[0].length;
        int colLen = grid.length;
        Queue<int[]> q = new ArrayDeque<>();
        q.add(start);
        while(!q.isEmpty()){
            int[] v = q.remove();
            int r = v[0];
            int c = v[1];
            visited[r][c] = true;
            //top
            if(r-1 >= 0 && grid[r-1][c] == '1' && !visited[r-1][c]){
                q.add(new int[]{r-1,c});
                visited[r-1][c] = true;
            }
            // //top-right
            // if(r-1 >= 0 && c+1 < rowLen && grid[r-1][c+1] == '1' && !visited[r-1][c+1]){
            //     q.add(new int[]{r-1,c+1});
            //     visited[r-1][c+1] = true;
            // }
            //right
            if(c+1 < rowLen && grid[r][c+1] == '1' && !visited[r][c+1]){
                q.add(new int[]{r,c+1});
                visited[r][c+1] = true;
            }
            // //bottom-right
            // if(r+1 < colLen && c+1 < rowLen && grid[r+1][c+1] == '1' && !visited[r+1][c+1]){
            //     q.add(new int[]{r+1,c+1});
            //     visited[r+1][c+1] = true;
            // }
            //bottom
            if(r+1 < colLen && grid[r+1][c] == '1' && !visited[r+1][c]){
                q.add(new int[]{r+1,c});
                visited[r+1][c] = true;
            }
            // //bottom-left
            // if(r+1 < colLen && c-1 >= 0 && grid[r+1][c-1] == '1' && !visited[r+1][c-1]){
            //     q.add(new int[]{r+1,c-1});
            //     visited[r+1][c-1] = true;
            // }
            //left
            if(c-1 >= 0 && grid[r][c-1] == '1' && !visited[r][c-1]){
                q.add(new int[]{r,c-1});
                visited[r][c-1] = true;
            }
            // //top-left
            // if(r-1 >= 0 && c-1 >= 0 && grid[r-1][c-1] == '1' && !visited[r-1][c-1]){
            //     q.add(new int[]{r-1,c-1});
            //     visited[r-1][c-1] = true;
            // }
        }
    }
}
