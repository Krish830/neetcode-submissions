class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        boolean[] vis= new boolean[numCourses]; 
        boolean[] recPath= new boolean[numCourses];
        for(int i=0;i< numCourses; i++) { 
            if(!vis[i]){ 
                if(isCycleDfs(i, prerequisites, vis, recPath )) { 
                    return false; // since there is cycle present, then all the courses can't be completed. 
                }
            }
        }
        return true; //Only when there is no cycle present in the courses prerequisites, the courses can be completed.  
    }

  public boolean  isCycleDfs( int i, int[][] prerequisites, boolean[] vis, boolean [] recPath) { 

        vis[i] =true; 
        recPath[i] = true; 
        for(int j=0; j<prerequisites.length; j++) { 
            int v=prerequisites[j][0]; 
            int u= prerequisites[j][1];


            if(u==i) { 
                if(!vis[v]) { 
                    if( isCycleDfs(v, prerequisites, vis, recPath)) { 
                        return true;
                    } 
                }
                else if(recPath[v]) { 
                    return true;
                }
            }
        }
        recPath[i]= false; 
        return false;
    }
}
