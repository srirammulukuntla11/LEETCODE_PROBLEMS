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
    public int goodNodes(TreeNode root) {
        return dfs(root,Integer.MIN_VALUE);
    }
  public static int dfs(TreeNode node,int maxSoFar)
{
	int cnt = 0;
	if(node == null) return 0;
	if(node.val >= maxSoFar)	
	{
		cnt++;
	}
	maxSoFar = Math.max(maxSoFar,node.val);
	cnt += dfs(node.left,maxSoFar);
	cnt += dfs(node.right,maxSoFar);
	return cnt;
}

}