package dsa10.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class DepthFirstSearch {
    public static List<Integer> traverse(List<List<Integer>> graph, int start) {
        java.util.Objects.checkIndex(start, graph.size());
        List<Integer> order = new ArrayList<>();
        boolean[] visited = new boolean[graph.size()];
        Deque<Integer> pending = new ArrayDeque<>();
        pending.push(start);
        while (!pending.isEmpty()) {
            int vertex = pending.pop();
            if (visited[vertex]) {
                continue;
            }
            visited[vertex] = true;
            order.add(vertex);
            List<Integer> neighbors = graph.get(vertex);
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                if (!visited[neighbors.get(i)]) {
                    pending.push(neighbors.get(i));
                }
            }
        }
        return order;
    }

    public static void main(String[] args) {
        System.out.println(traverse(List.of(List.of(1, 2), List.of(3), List.of(3), List.of()), 0));
    }
}
