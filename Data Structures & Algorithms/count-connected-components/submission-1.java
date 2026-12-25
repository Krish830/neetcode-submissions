class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++) { 
            adj.add(new ArrayList<>());
        } 
        for(int[] edge: edges) { 
            adj.get(edge[0]).add(edge[1]); 
            adj.get(edge[1]).add(edge[0]);
        }
        int components= 0;
        boolean[] vis= new boolean[n];
        for(int i=0;i<n;i++) { 
            if(vis[i]==false){
            dfs(i,vis, adj);
            components++;
            }
        }
        return components;
    }
    public void dfs(int i, boolean[] vis, List<List<Integer>> adj ){ 

        vis[i] = true; 
        for(int neighbor: adj.get(i)){ 
            if(!vis[neighbor]){ 
                dfs(neighbor, vis, adj); 
            }
        }
    }
}
