package dsa11.trie;

import java.util.ArrayList;
import java.util.List;

public class PrefixProblems {
    public static List<String> autocomplete(TrieInsertSearch trie, String prefix) {
        List<String> words = new ArrayList<>();
        collect(trie.findNode(prefix), new StringBuilder(prefix), words);
        return words;
    }

    private static void collect(TrieInsertSearch.Node node, StringBuilder path, List<String> words) {
        if (node == null) {
            return;
        }
        if (node.terminal) {
            words.add(path.toString());
        }
        for (int letter = 0; letter < 26; letter++) {
            if (node.children[letter] != null) {
                path.append((char) ('a' + letter));
                collect(node.children[letter], path, words);
                path.deleteCharAt(path.length() - 1);
            }
        }
    }

    public static void main(String[] args) {
        TrieInsertSearch trie = new TrieInsertSearch();
        trie.insert("apple");
        trie.insert("app");
        trie.insert("bat");
        System.out.println(autocomplete(trie, "ap")); // [app, apple]
    }
}
