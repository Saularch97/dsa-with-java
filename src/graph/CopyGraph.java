package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}

// perform an dfs
// dfs we be executed in node and his neighbors
// we need to store the already copy nodes to prevent infinite cycles
class Solution {
    HashMap<Node, Node> map = new HashMap<>();

    public Node cloneGraph(Node node) {
        if (node == null) return node;

        return dfs(node);
    }

    Node dfs(Node node) {
        if (map.containsKey(node)) {
            return map.get(node);
        }

        Node copy = new Node(node.val);
        
        map.put(node, copy);

        for (Node nei : node.neighbors)
        {
            copy.neighbors.add(dfs(nei));
        }

        return copy;
    }
}
