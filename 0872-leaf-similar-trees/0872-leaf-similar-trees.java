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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> li1 = new ArrayList<>();
        ArrayList<Integer> li2 = new ArrayList<>();
        collectLeaves(root1,li1);
        collectLeaves(root2,li2);
        return li1.equals(li2);

    }
    public static void collectLeaves(TreeNode node,ArrayList<Integer> li)
    {
        if(node == null) return;
        if(node.left == null && node.right == null)
        {
            li.add(node.val);
            return;
        }
        collectLeaves(node.left,li);
        collectLeaves(node.right,li);
    }
}