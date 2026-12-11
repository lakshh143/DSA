class Solution {

    public int numIslands(char[][] grid) {
        int m=grid.length,n=grid[0].length;
        boolean[][] vis=new boolean[m][n];
        int count=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && vis[i][j]==false){
                    dfs(i,j,vis,grid);
                    count++;
                }
            }
        }
        return count;
    }
    private void dfs(int r,int c,boolean[][] vis,char[][] grid){
        int m=grid.length,n=grid[0].length;
        if(r<0 || c<0 || r>=m || c>=n || grid[r][c]=='0'||vis[r][c]){
            return;
        }
        vis[r][c]=true;
        dfs(r-1,c,vis,grid);
        dfs(r+1,c,vis,grid);
        dfs(r,c-1,vis,grid);
        dfs(r,c+1,vis,grid);

    }
}