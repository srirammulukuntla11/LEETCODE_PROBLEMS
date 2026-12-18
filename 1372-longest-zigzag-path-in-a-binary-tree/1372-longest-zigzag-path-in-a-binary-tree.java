
class Solution {
    int max = 0;

    public int longestZigZag(TreeNode root) {
        dfs(root, 0, 0);
        return max;
    }

    public void dfs(TreeNode node, int leftLength, int rightLength) {
        if (node == null) return;

        max = Math.max(max, Math.max(leftLength, rightLength));

        dfs(node.left, rightLength + 1, 0);

        dfs(node.right, 0, leftLength + 1);
    }
}
