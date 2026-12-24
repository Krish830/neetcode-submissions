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
     int prevOrder=0;    // doing the order traversal; left--> root ---> right
    public int kthSmallest(TreeNode root, int k) {
        if(root == null) { 
            return -1; // returning -1 because of this constraint 0 <= Node.val <= 10,000
        }
        if(root.left != null) {                 // left subtree 
            int leftans= kthSmallest(root.left, k);
            if(leftans != -1) { 
                return leftans;
            }
        }

        if(prevOrder+1 == k) { 
            return root.val;
        }
        prevOrder ++;

        if(root.right != null) {                 // right subtree 
            int rightans= kthSmallest(root.right, k);
            if(rightans!= -1) { 
                return rightans;
            }
        }


        return -1; // atlast if we didn't find the answer we return -1. 





    }
}
