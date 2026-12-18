package dsa10.graphs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {
    public record Edge(int to, int weight) {}
    private record State(int vertex, long distance) {}

    public static long[] shortestPaths(List<List<Edge>> graph, int start) {
        java.util.Objects.checkIndex(start, graph.size());
        for (List<Edge> edges : graph) {
            for (Edge edge : edges) {
                java.util.Objects.checkIndex(edge.to(), graph.size());
                if (edge.weight() < 0) {
                    throw new IllegalArgumentException("Dijkstra requires nonnegative weights");
                }
            }
        }
        long[] distance = new long[graph.size()];
        Arrays.fill(distance, Long.MAX_VALUE);
        distance[start] = 0;
        PriorityQueue<State> pending = new PriorityQueue<>(Comparator.comparingLong(State::distance));
        pending.add(new State(start, 0));
        while (!pending.isEmpty()) {
            State current = pending.remove();
            if (current.distance() != distance[current.vertex()]) {
                continue;
            }
            for (Edge edge : graph.get(current.vertex())) {
                long candidate = current.distance() + edge.weight();
                if (candidate < distance[edge.to()]) {
                    distance[edge.to()] = candidate;
                    pending.add(new State(edge.to(), candidate));
                }
            }
        }
        return distance;
    }

    public static void main(String[] args) {
        List<List<Edge>> graph = List.of(
                List.of(new Edge(1, 4), new Edge(2, 1)),
                List.of(),
                List.of(new Edge(1, 2)));
        System.out.println(Arrays.toString(shortestPaths(graph, 0))); // [0, 3, 1]
    }
}
