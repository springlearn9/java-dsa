package dsa11.trie;

public class TrieInsertSearch {
    static class Node {
        final Node[] children = new Node[26];
        boolean terminal;
    }

    final Node root = new Node();

    static void validate(String word) {
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) < 'a' || word.charAt(i) > 'z') {
                throw new IllegalArgumentException("Only lowercase ASCII letters a-z are accepted");
            }
        }
    }

    public void insert(String word) {
        validate(word);
        Node current = root;
        for (int i = 0; i < word.length(); i++) {
            int letter = word.charAt(i) - 'a';
            if (current.children[letter] == null) {
                current.children[letter] = new Node();
            }
            current = current.children[letter];
        }
        current.terminal = true;
    }

    Node findNode(String prefix) {
        validate(prefix);
        Node current = root;
        for (int i = 0; i < prefix.length() && current != null; i++) {
            current = current.children[prefix.charAt(i) - 'a'];
        }
        return current;
    }

    public boolean contains(String word) {
        Node node = findNode(word);
        return node != null && node.terminal;
    }

    public static void main(String[] args) {
        TrieInsertSearch trie = new TrieInsertSearch();
        trie.insert("apple");
        System.out.println(trie.contains("apple")); // true
        System.out.println(trie.contains("app")); // false
    }
}
