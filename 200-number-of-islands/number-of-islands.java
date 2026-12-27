class Solution {
    public void dfs(int i,int j,boolean vis[][],char grid[][],int m,int n){
        if(i<0||j<0 || i>=n || j>=m || vis[i][j] || grid[i][j] != '1'){
            return;
        }
        vis[i][j]=true;
        //calling dfs for neighbours
        dfs(i-1,j,vis,grid,m,n);//top
        dfs(i+1,j,vis,grid,m,n);//bottom
        dfs(i,j-1,vis,grid,m,n);//left
        dfs(i,j+1,vis,grid,m,n);//right
    }
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean vis[][]=new boolean[n][m];
        int islands=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1' && !vis[i][j]){
                    dfs(i,j,vis,grid,m,n);
                    islands++;
                }
            }
        }
        return islands;
    }
}