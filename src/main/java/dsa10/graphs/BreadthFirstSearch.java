package dsa10.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class BreadthFirstSearch {
    public static List<Integer> traverse(List<List<Integer>> graph, int start) {
        java.util.Objects.checkIndex(start, graph.size());
        List<Integer> order = new ArrayList<>();
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> pending = new ArrayDeque<>();
        pending.add(start);
        visited[start] = true;
        while (!pending.isEmpty()) {
            int vertex = pending.remove();
            order.add(vertex);
            for (int neighbor : graph.get(vertex)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    pending.add(neighbor);
                }
            }
        }
        return order;
    }

    public static void main(String[] args) {
        System.out.println(traverse(List.of(List.of(1, 2), List.of(3), List.of(3), List.of()), 0));
    }
}
