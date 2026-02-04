package trie;

class Node {
    public boolean isWord;
    public Node[] children= new Node[26];

    Node() {}
}

class Trie {

    private Node root;

    public Trie() {
        root = new Node();
    }
    
    public void insert(String word) {
        Node current = root;

        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            if (current.children[c - 'a'] == null) {
                current.children[c - 'a'] = new Node();
            }

            current = current.children[c - 'a'];
        }

        current.isWord = true;
    }
    
    public boolean search(String word) {
        Node current = root;

        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            if (current.children[c - 'a'] == null) {
                return false;
            }

            current = current.children[c - 'a'];
        }

        return current.isWord;
    }
    
    public boolean startsWith(String prefix) {
        Node current = root;

        for(int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);

            if (current.children[c - 'a'] == null) {
                return false;
            }

            current = current.children[c - 'a'];
        }

        return true;
    }
}
