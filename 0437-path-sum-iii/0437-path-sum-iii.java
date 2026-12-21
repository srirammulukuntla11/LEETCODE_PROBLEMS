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
    public static int countPaths(TreeNode node,long remainingSum)
    {
        if(node == null) return 0;
        remainingSum -= node.val;
        int count = 0;
        if(remainingSum == 0)
        {
            count = 1;
        } 
        count += countPaths(node.left,remainingSum);
        count += countPaths(node.right,remainingSum);
        return count;

    }
    public int pathSum(TreeNode root, int targetSum) {
        if(root == null) return 0;
        int count = countPaths(root,targetSum);
        count += pathSum(root.left,targetSum);
        count += pathSum(root.right,targetSum);
        return count;
    }
}