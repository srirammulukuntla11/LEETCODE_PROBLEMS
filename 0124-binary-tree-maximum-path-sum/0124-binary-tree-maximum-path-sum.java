class Solution {
    public int maxPathSum(TreeNode root) {
        int[] max = new int[]{Integer.MIN_VALUE};
        find(root, max);
        return max[0];
    }

    public int find(TreeNode root, int[] max) {
        if (root == null) return 0;

        int ls = Math.max(0, find(root.left, max));
        int rs = Math.max(0, find(root.right, max));

        max[0] = Math.max(max[0], ls + rs + root.val);

        return root.val + Math.max(ls, rs);
    }
}