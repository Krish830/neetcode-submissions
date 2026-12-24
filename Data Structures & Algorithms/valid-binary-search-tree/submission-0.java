/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isValidBST(TreeNode root) {
     return  helper(root, null, null);
        
    }


    boolean helper(TreeNode node, TreeNode min, TreeNode max) { 

        if(node==null) {  // a null can be a binary search tree 
            return true;
        }

        if(min!= null && node.val<= min.val) { 
            return false;
        }
        if(max!= null && node.val>=max.val) { 
            return false;
        }

        return helper(node.left, min, node) && helper(node.right, node, max);
    }
}
