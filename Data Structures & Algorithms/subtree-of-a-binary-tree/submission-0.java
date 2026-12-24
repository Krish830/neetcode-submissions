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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if(subRoot==null) {  // if the subroot is null, then it is subtree of root
            return true; 
        }
        if(root==null) {   // if the root is null, then the subroot is not subtree of root
            return false;        }
        if( isSame(root,subRoot)) { 
            return true;        }  
        return isSubtree(root.left, subRoot) || isSubtree(root.right,subRoot);
    }

    private boolean isSame(TreeNode p, TreeNode q) {
        if (p == null && q == null) {   // if both trees are null, then trees are same
            return true;
        }
        if (p == null || q == null) {  // if either of the trees are null, they are not same
            return false;
        }
        return p.val == q.val && isSame(p.left, q.left) && isSame(p.right, q.right);
    }
}
