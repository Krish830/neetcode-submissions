class Solution {
    int m; int n ;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        
        m= heights.length;// no. of row 
        n= heights[0].length;  // number of column 
        List<List<Integer>> ans = new  ArrayList<>();
        boolean[][] pacificVisited =new boolean[m][n];
        boolean[][] atlanticVisited=new boolean[m][n];
        // pacific touches the first column and the first  row
        // atlantic touches the last column and the last row

        for(int i=0;i<m;i++) { 
            dfs(heights, i,0 , Integer.MIN_VALUE, pacificVisited ); // pacific visited
            dfs(heights, i,n-1 , Integer.MIN_VALUE, atlanticVisited ); // atlantic visited 
        }

         for(int j=0;j<n;j++) { 
            dfs(heights, 0, j, Integer.MIN_VALUE,pacificVisited ); // pacific visited
            dfs(heights, m-1,j , Integer.MIN_VALUE,atlanticVisited ); // atlantic vistied
        }
        for( int i=0; i< m ;i++) { 
            for( int j=0;j< n; j++) { 
                if(atlanticVisited[i][j] && pacificVisited[i][j]) { 
                  ans.add(Arrays.asList(i, j));
                }
            }
        }
        return ans; 
    }

    int [][] directions= { {0,1 }, { 0,-1}, { 1,0}, { -1,0}};
     public void dfs(int[][] heights, int i, int j, int prevValue, boolean[][] visited) { 
        if(i<0 ||j <0 ||i >=m|| j >=n || visited[i][j] || heights[i][j]< prevValue) { 
            return; 
        }

        visited[i][j] = true; 
        for(int[] d: directions) { 
            int new_i= i+d[0]; 
            int new_j= j+d[1]; 
            dfs(heights, new_i, new_j, heights[i][j], visited) ;
        }

    }
}
