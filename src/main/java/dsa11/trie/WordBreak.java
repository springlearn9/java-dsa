package dsa11.trie;

import java.util.List;

public class WordBreak {
    public static boolean canSegment(String text, List<String> dictionary) {
        TrieInsertSearch.validate(text);
        TrieInsertSearch trie = new TrieInsertSearch();
        for (String word : dictionary) {
            if (word.isEmpty()) {
                throw new IllegalArgumentException("Dictionary words must be nonempty");
            }
            trie.insert(word);
        }
        boolean[] reachable = new boolean[text.length() + 1];
        reachable[0] = true;
        for (int start = 0; start < text.length(); start++) {
            if (!reachable[start]) {
                continue;
            }
            TrieInsertSearch.Node current = trie.root;
            for (int end = start; end < text.length(); end++) {
                current = current.children[text.charAt(end) - 'a'];
                if (current == null) {
                    break;
                }
                if (current.terminal) {
                    reachable[end + 1] = true;
                }
            }
        }
        return reachable[text.length()];
    }

    public static void main(String[] args) {
        System.out.println(canSegment("leetcode", List.of("leet", "code"))); // true
    }
}
