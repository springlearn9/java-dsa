package learning;

import dsa08.recursion.Backtracking;
import dsa08.recursion.DivideAndConquer;
import dsa08.recursion.Memoization;
import dsa08.recursion.TreeGraphRecursion;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class RecursionTest {
    @Test
    void backtrackingCopiesIndependentPaths() {
        List<List<Integer>> subsets = Backtracking.subsets(new int[]{1, 2});
        assertEquals(List.of(List.of(), List.of(2), List.of(1), List.of(1, 2)), subsets);
        subsets.get(0).add(99);
        assertEquals(List.of(2), subsets.get(1));
        assertEquals(List.of(List.of()), Backtracking.subsets(new int[0]));
    }

    @Test
    void mergeSortAgreesWithJdkAndPreservesInput() {
        Random random = new Random(8);
        for (int size = 0; size < 60; size++) {
            int[] values = random.ints(size, -20, 21).toArray();
            int[] original = values.clone();
            int[] expected = values.clone();
            Arrays.sort(expected);
            assertArrayEquals(expected, DivideAndConquer.mergeSort(values));
            assertArrayEquals(original, values);
        }
    }

    @Test
    void recursiveReachabilityHandlesCyclesAndDisconnectedVertices() {
        List<List<Integer>> graph = List.of(List.of(1), List.of(0, 2), List.of(1), List.of());
        assertEquals(3, TreeGraphRecursion.reachableCount(graph, 0));
        assertEquals(1, TreeGraphRecursion.reachableCount(graph, 3));
        assertThrows(IndexOutOfBoundsException.class,
                () -> TreeGraphRecursion.reachableCount(List.of(), 0));
    }

    @Test
    void memoizationHonorsLongBoundaries() {
        assertEquals(0, Memoization.fibonacci(0));
        assertEquals(1, Memoization.fibonacci(1));
        assertEquals(55, Memoization.fibonacci(10));
        assertEquals(7540113804746346429L, Memoization.fibonacci(92));
        assertThrows(IllegalArgumentException.class, () -> Memoization.fibonacci(-1));
        assertThrows(IllegalArgumentException.class, () -> Memoization.fibonacci(93));
    }
}
