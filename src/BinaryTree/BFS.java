package BinaryTree;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class BFS {
    // these two solutions are iterative


    private Queue<Node> queue = new ArrayDeque<>();
    private Stack<Node> stack = new Stack<>();

    public void bfs(Node root) {

        if(root == null) return;

        queue.add(root);

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }
    }

    // most used
    public void dfsRecursive(Node root) {
        if (root == null) return;

        System.out.println(root.data); // visita o nó atual
        dfsRecursive(root.left);       // percorre a subárvore esquerda
        dfsRecursive(root.right);      // percorre a subárvore direita
    }

    public void dfs(Node root) {

        if(root == null) return;

        stack.add(root);

        while (!stack.isEmpty()) {

            Node current = stack.pop();
            System.out.println(current.data);
            if (current.left != null) stack.add(current.left);
            if (current.right != null) stack.add(current.right);
        }
    }
}
