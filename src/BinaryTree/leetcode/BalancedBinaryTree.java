package BinaryTree.leetcode;

public class    BalancedBinaryTree {
    public boolean isBalanced(TreeNode root) {
        if (root == null) return true;
        int left = getHeight(root.left);
        int right = getHeight(root.right);

        return Math.abs(left - right) <= 1 && isBalanced(root.left) && isBalanced(root.right);
    }

    int getHeight(TreeNode node) {
        if (node == null) return 0;

        return 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }


    public boolean isBalanced2(TreeNode root) {
        if (root == null) return true;

        return checkHeight(root) != -1;
    }

    int checkHeight(TreeNode root)
    {
        if (root == null) return 0;

        int l = checkHeight(root.left);
        if (l == -1) return -1;


        int r = checkHeight(root.right);
        if (r == -1) return -1;

        if (Math.abs(l - r) > 1) return -1;

        return 1 + Math.max(l, r);
    }
}
