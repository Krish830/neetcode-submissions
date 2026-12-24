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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        
        if(root==null)
        { return null;}
        int curr= root.val;
        if(curr<p.val && curr<q.val){ 
            return lowestCommonAncestor(root.right, p, q); // if both the values are greater thean the root value in binary search tree, they will lie in right side of tree
        }

        if(curr>p.val && curr>q.val){ 
            return lowestCommonAncestor(root.left,p, q);
        }
 // if both the values are less than the root value in binary search tree, they will lie in left side of tree

        return root;  // if we can't determine whether they are completely present in left or right, then root is the intersection  point. 
    }
}
