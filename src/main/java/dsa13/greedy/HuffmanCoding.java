package dsa13.greedy;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCoding {
    private record Node(Character symbol, long frequency, char minimumSymbol, Node left, Node right) {}

    public static Map<Character, String> codes(Map<Character, Integer> frequencies) {
        PriorityQueue<Node> nodes = new PriorityQueue<>(
                Comparator.comparingLong(Node::frequency).thenComparingInt(Node::minimumSymbol));
        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            char symbol = java.util.Objects.requireNonNull(entry.getKey());
            if (entry.getValue() <= 0) {
                throw new IllegalArgumentException("Frequencies must be positive");
            }
            nodes.add(new Node(symbol, entry.getValue(), symbol, null, null));
        }
        while (nodes.size() > 1) {
            Node left = nodes.remove();
            Node right = nodes.remove();
            nodes.add(new Node(null, left.frequency() + right.frequency(),
                    (char) Math.min(left.minimumSymbol(), right.minimumSymbol()), left, right));
        }
        Map<Character, String> result = new LinkedHashMap<>();
        if (!nodes.isEmpty()) {
            assign(nodes.remove(), new StringBuilder(), result);
        }
        return result;
    }

    private static void assign(Node node, StringBuilder prefix, Map<Character, String> result) {
        if (node.symbol() != null) {
            result.put(node.symbol(), prefix.isEmpty() ? "0" : prefix.toString());
            return;
        }
        prefix.append('0');
        assign(node.left(), prefix, result);
        prefix.setCharAt(prefix.length() - 1, '1');
        assign(node.right(), prefix, result);
        prefix.deleteCharAt(prefix.length() - 1);
    }

    public static void main(String[] args) {
        System.out.println(codes(Map.of('a', 5, 'b', 9, 'c', 12, 'd', 13, 'e', 16, 'f', 45)));
    }
}
