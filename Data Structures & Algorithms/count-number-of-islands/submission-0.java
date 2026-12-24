class Solution {
    
    public void dfs(char[][] grid, int i, int j, int m, int n, boolean[][] vis) { 
        
        if(i< 0|| j<0 || i>=m || j>=n || grid[i][j]=='0' || vis[i][j]) { 
            return;
        }
        vis[i][j]=true; 
        dfs(grid, i,j-1,m,n, vis ); // left neighbor
        dfs(grid, i-1,j,m,n, vis ); //top
        dfs(grid, i,j+1,m,n, vis ); // right
        dfs(grid, i+1,j,m,n, vis ); // bottom
    }

    public int numIslands(char[][] grid) {
        int m= grid.length; 
        int n= grid[0].length; 
        int island=0;
        boolean [][] vis= new boolean[m][n];
        for(int i=0;i<m;i++) { 
            for(int j=0;j<n;j++) {
                if(grid[i][j] =='1' && !vis[i][j]){ 
                    dfs(grid,i,j,m,n,vis);
                    island++;
                }
            }
        }
        return island;
    }
}
