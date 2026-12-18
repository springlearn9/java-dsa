package learning;

import dsa10.graphs.BreadthFirstSearch;
import dsa10.graphs.DepthFirstSearch;
import dsa10.graphs.Dijkstra;
import dsa10.graphs.TopologicalSort;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class GraphsTest {
    @Test
    void breadthAndDepthOrdersRespectAdjacencyOrder() {
        List<List<Integer>> graph = List.of(List.of(1, 2), List.of(3), List.of(3), List.of(), List.of());
        assertEquals(List.of(0, 1, 2, 3), BreadthFirstSearch.traverse(graph, 0));
        assertEquals(List.of(0, 1, 3, 2), DepthFirstSearch.traverse(graph, 0));
        assertEquals(List.of(4), BreadthFirstSearch.traverse(graph, 4));
        assertEquals(List.of(4), DepthFirstSearch.traverse(graph, 4));
        List<List<Integer>> cyclic = List.of(List.of(0, 1, 1), List.of(0));
        assertEquals(List.of(0, 1), BreadthFirstSearch.traverse(cyclic, 0));
        assertEquals(List.of(0, 1), DepthFirstSearch.traverse(cyclic, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> BreadthFirstSearch.traverse(List.of(), 0));
        assertThrows(IndexOutOfBoundsException.class, () -> DepthFirstSearch.traverse(List.of(), 0));
    }

    @Test
    void dijkstraSkipsStaleStatesAndMarksUnreachableVertices() {
        List<List<Dijkstra.Edge>> graph = List.of(
                List.of(new Dijkstra.Edge(1, 4), new Dijkstra.Edge(2, 1)),
                List.of(), List.of(new Dijkstra.Edge(1, 2)), List.of());
        assertArrayEquals(new long[]{0, 3, 1, Long.MAX_VALUE}, Dijkstra.shortestPaths(graph, 0));
        List<List<Dijkstra.Edge>> large = List.of(List.of(new Dijkstra.Edge(1, Integer.MAX_VALUE)),
                List.of(new Dijkstra.Edge(2, Integer.MAX_VALUE)), List.of());
        assertEquals(4294967294L, Dijkstra.shortestPaths(large, 0)[2]);
        assertThrows(IllegalArgumentException.class, () -> Dijkstra.shortestPaths(
                List.of(List.of(), List.of(new Dijkstra.Edge(0, -1))), 0));
        assertThrows(IndexOutOfBoundsException.class, () -> Dijkstra.shortestPaths(
                List.of(List.of(new Dijkstra.Edge(1, 0))), 0));
    }

    @Test
    void dijkstraAgreesWithRepeatedRelaxation() {
        Random random = new Random(10);
        for (int trial = 0; trial < 50; trial++) {
            int size = 6;
            List<List<Dijkstra.Edge>> graph = new ArrayList<>();
            for (int from = 0; from < size; from++) {
                List<Dijkstra.Edge> edges = new ArrayList<>();
                for (int to = 0; to < size; to++) {
                    if (random.nextBoolean()) {
                        edges.add(new Dijkstra.Edge(to, random.nextInt(10)));
                    }
                }
                graph.add(edges);
            }
            long[] expected = new long[size];
            Arrays.fill(expected, Long.MAX_VALUE);
            expected[0] = 0;
            for (int round = 0; round < size - 1; round++) {
                for (int from = 0; from < size; from++) {
                    if (expected[from] != Long.MAX_VALUE) {
                        for (Dijkstra.Edge edge : graph.get(from)) {
                            expected[edge.to()] = Math.min(expected[edge.to()], expected[from] + edge.weight());
                        }
                    }
                }
            }
            assertArrayEquals(expected, Dijkstra.shortestPaths(graph, 0));
        }
    }

    @Test
    void topologicalOrderIncludesEveryVertexAndHonorsEdges() {
        List<List<Integer>> graph = List.of(List.of(1, 2), List.of(3), List.of(3), List.of(), List.of());
        List<Integer> order = TopologicalSort.sort(graph);
        assertEquals(graph.size(), order.stream().distinct().count());
        for (int from = 0; from < graph.size(); from++) {
            for (int to : graph.get(from)) {
                assertTrue(order.indexOf(from) < order.indexOf(to));
            }
        }
        assertEquals(List.of(), TopologicalSort.sort(List.of()));
        assertThrows(IllegalArgumentException.class, () -> TopologicalSort.sort(List.of(List.of(1), List.of(0))));
        assertThrows(IllegalArgumentException.class, () -> TopologicalSort.sort(List.of(List.of(0))));
    }
}
