package dsa08.recursion;

import java.util.List;

public class TreeGraphRecursion {
    public static int reachableCount(List<List<Integer>> graph, int start) {
        java.util.Objects.checkIndex(start, graph.size());
        return visit(graph, start, new boolean[graph.size()]);
    }

    private static int visit(List<List<Integer>> graph, int vertex, boolean[] visited) {
        if (visited[vertex]) {
            return 0;
        }
        visited[vertex] = true;
        int count = 1;
        for (int neighbor : graph.get(vertex)) {
            count += visit(graph, neighbor, visited);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(reachableCount(List.of(List.of(1), List.of(0, 2), List.of(1)), 0)); // 3
    }
}
