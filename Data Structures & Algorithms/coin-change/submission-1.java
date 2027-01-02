class Solution {
     
    public int coinChange(int[] coins, int amount) {
       
       int INF= (int)1e9;
        int n= coins.length; 
        int[][]dp= new int[n][amount+1];
        for (int[] row : dp) {
        Arrays.fill(row, -1);
        }
        int ans= numOfWays(n-1, amount, coins,dp); 
        if(ans>=INF){ 
            return -1;
        }
        else return ans;
        
    }

    public int numOfWays(int i, int amount, int[] coins, int [][]dp) { 
        int INF= (int)1e9;
        if(i==0) { 
            if(amount % coins[0]==0) { 
                return amount/ coins[0];
            }
            else 
            return INF;
        }
        if(dp[i][amount] !=-1) {
            return dp[i][amount];
        }
        
        int notTake= 0+numOfWays(i-1, amount, coins,dp); 
        int take= Integer.MAX_VALUE;
        if(coins[i]<=amount) { 
             take= 1+ numOfWays(i, amount-coins[i], coins, dp);
        }
        
        return dp[i][amount]=Math.min(take, notTake); 
    }
}
