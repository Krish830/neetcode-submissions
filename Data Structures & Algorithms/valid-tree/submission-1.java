class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length!= n-1) { // Should not have less or more than n-1 edges for n length graph 
            return false;
        }
        //Building a "Neighbor Directory"
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++) { 
            adj.add(new ArrayList<>());
        }
        for (int[] edge: edges) { 
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }  // Because the connections go both ways (undirected), [0, 1] adds 1 to 0's list and 0 to 1's list.

        boolean[] vis= new boolean[n];


           if (hasCycle(0, -1, vis, adj)) {
            return false;
        }
        for(boolean v: vis) { 
            if(!v) { 
                return false; 
            }
        }
        return true; 
    }

    private boolean hasCycle(int node, int parent, boolean[] vis, List<List<Integer>> adj) { 

        vis[node] =true; 
        for( int neighbor: adj.get(node)) { 
            if(neighbor==parent) { 
                continue;
            }
            if(vis[neighbor] || hasCycle(neighbor,node, vis, adj)) { 
                return true; 
            }
        }

        return false;
    }
}
