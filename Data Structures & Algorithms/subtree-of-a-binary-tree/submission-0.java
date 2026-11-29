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

        if(subRoot == null)  return false;
        if(root == null)  return false;

        if (isSameTree(root, subRoot)) {
            return true;
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);

    }

    private boolean isSameTree(TreeNode p, TreeNode q) {
        // Both nodes are null -> structure matches at this branch
        if (p == null && q == null) return true;
        // One is null or values differ -> mismatch
        if (p == null || q == null || p.val != q.val) return false;
        
        // Recursively verify both left and right children match
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

}
