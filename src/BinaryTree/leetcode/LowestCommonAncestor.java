package BinaryTree.leetcode;


class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { val = x; }
}

class LowestCommonAncestor {
    public TreeNode solution(TreeNode root, TreeNode p, TreeNode q) {

        if (p.val < root.val && q.val < root.val) {
            return solution(root.left, p, q);
        }

        if (p.val > root.val && q.val > root.val) {
            return solution(root.right, p, q);
        }
        return root;
    }

    public TreeNode iterativeSolution(TreeNode root, TreeNode p, TreeNode q) {

        if (p.val < root.val && q.val < root.val) {
            return solution(root.left, p, q);
        }

        if (p.val > root.val && q.val > root.val) {
            return solution(root.right, p, q);
        }
        return root;
    }
}
