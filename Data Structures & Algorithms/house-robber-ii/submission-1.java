class Solution {
    public int helper(int []nums, int st, int end) { 
        int n=nums.length; 
        int first= nums[st]; 
        int second=  Math.max(nums[st+1],nums[st]);
        int res= second; 
        for(int i=st+2; i<=end;i++) { 
            res= Math.max(second, first+nums[i]);
            first=second;
            second=res;
        }
        return res;
    }
    
    public int rob(int[] nums) {
        
        int n=nums.length; 
        if(n==1) { 
            return nums[0]; 
        }
        if(n==2) { 
            return Math.max(nums[0], nums[1]);
        }

        return Math.max(helper(nums, 0,n-2), helper(nums, 1,n-1));
        
    }
}
