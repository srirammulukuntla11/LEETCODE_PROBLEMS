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
    public static void dfs(TreeNode node,int remainingSum,List<Integer> li,List<List<Integer>> res)
    {
        if(node == null) return;
        li.add(node.val);
        remainingSum = remainingSum - node.val;
        if(node.left == null && node.right == null)
        {
            if(remainingSum == 0)
            {
                    res.add(new ArrayList<>(li));
            }
        }
        else{
            dfs(node.left,remainingSum,li,res);
            dfs(node.right,remainingSum,li,res);
        }
        li.remove(li.size() - 1);

    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> li = new ArrayList<>();
        dfs(root,targetSum,li,res);
        return res;
    }
}