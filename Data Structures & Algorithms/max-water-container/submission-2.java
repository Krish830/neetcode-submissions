class Solution {
    public int maxArea(int[] heights) {
        int maxwater=0;
        int left=0;
        int right=heights.length-1;
        while(left<right)
       {
        int w=right-left;
        int minheight=Math.min(heights[left],heights[right]);
        int currwater= minheight*w;
        maxwater=Math.max(currwater,maxwater);
        if(heights[left]<heights[right]) {
           left++;

        }
        else right--;
        


       } 
       return maxwater;

    }
}
