class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int rowLen = grid[0].length;
        int colLen = grid.length;
        boolean[][] visited = new boolean[colLen][rowLen];
        int maxArea = 0;
        for(int i = 0; i < colLen; i++){
            for(int j = 0; j < rowLen; j++){
                if(grid[i][j] == 1 && !visited[i][j]){
                    maxArea = Math.max(maxArea, bfs(grid, visited, new int[]{i,j}));
                }
            }
        }
        return maxArea;
    }

    public int bfs(int[][] grid, boolean[][] visited, int[] start){
        int area = 0;
        int rowLen = grid[0].length;
        int colLen = grid.length;
        Queue<int[]> q = new ArrayDeque<>();
        q.add(start);
        while(!q.isEmpty()){
            int[] v = q.remove();
            int r = v[0];
            int c = v[1];
            visited[r][c] = true;
            area++;

            //top
            if(r-1 >= 0 && grid[r-1][c] == 1 && !visited[r-1][c]){
                q.add(new int[]{r-1,c});
                visited[r-1][c] = true;
            }
        
            //right
            if(c+1 < rowLen && grid[r][c+1] == 1 && !visited[r][c+1]){
                q.add(new int[]{r,c+1});
                visited[r][c+1] = true;
            }
            
            //bottom
            if(r+1 < colLen && grid[r+1][c] == 1 && !visited[r+1][c]){
                q.add(new int[]{r+1,c});
                visited[r+1][c] = true;
            }
            
            //left
            if(c-1 >= 0 && grid[r][c-1] == 1 && !visited[r][c-1]){
                q.add(new int[]{r,c-1});
                visited[r][c-1] = true;
            }
        }
        return area;
    }
}
