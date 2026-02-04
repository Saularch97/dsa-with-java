package BinaryTree.leetcode;

public class DiameterOfBinaryTree {

    int res = 0;

    public int diameterOfBinaryTree(TreeNode root) {

        diameter(root);

        return res;
    }

    int diameter(TreeNode curr) {
        if (curr == null) return 0;

        int left = diameter(curr.left);
        int right = diameter(curr.right);

        res = Math.max(res, left + right);

        return Math.max(left, right) + 1;
    }
}
