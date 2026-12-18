package dsa10.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class TopologicalSort {
    public static List<Integer> sort(List<List<Integer>> graph) {
        int[] indegree = new int[graph.size()];
        for (List<Integer> neighbors : graph) {
            for (int neighbor : neighbors) {
                indegree[neighbor]++;
            }
        }
        Queue<Integer> ready = new ArrayDeque<>();
        for (int vertex = 0; vertex < graph.size(); vertex++) {
            if (indegree[vertex] == 0) {
                ready.add(vertex);
            }
        }
        List<Integer> order = new ArrayList<>();
        while (!ready.isEmpty()) {
            int vertex = ready.remove();
            order.add(vertex);
            for (int neighbor : graph.get(vertex)) {
                if (--indegree[neighbor] == 0) {
                    ready.add(neighbor);
                }
            }
        }
        if (order.size() != graph.size()) {
            throw new IllegalArgumentException("A directed cycle prevents topological sorting");
        }
        return order;
    }

    public static void main(String[] args) {
        System.out.println(sort(List.of(List.of(1, 2), List.of(3), List.of(3), List.of())));
    }
}
