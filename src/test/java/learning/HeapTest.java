package learning;

import dsa09.heap.HeapSort;
import dsa09.heap.PriorityQueueDemo;
import dsa09.heap.TopKElements;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class HeapTest {
    @Test
    void priorityQueueUsesPriorityThenName() {
        PriorityQueueDemo.Task a = new PriorityQueueDemo.Task("A", 1);
        PriorityQueueDemo.Task b = new PriorityQueueDemo.Task("B", 1);
        PriorityQueueDemo.Task c = new PriorityQueueDemo.Task("C", 2);
        assertEquals(List.of(a, b, c), PriorityQueueDemo.schedule(List.of(c, b, a)));
        assertEquals(List.of(), PriorityQueueDemo.schedule(List.of()));
    }

    @Test
    void topKIncludesDuplicatesAndRejectsInvalidCounts() {
        assertEquals(List.of(12, 11, 5), TopKElements.largest(new int[]{3, 1, 5, 12, 2, 11}, 3));
        assertEquals(List.of(5, 5), TopKElements.largest(new int[]{5, 1, 5}, 2));
        assertEquals(List.of(-1, -3), TopKElements.largest(new int[]{-3, -1}, 2));
        assertEquals(List.of(), TopKElements.largest(new int[0], 0));
        assertThrows(IllegalArgumentException.class, () -> TopKElements.largest(new int[]{1}, 2));
        assertThrows(IllegalArgumentException.class, () -> TopKElements.largest(new int[]{1}, -1));
    }

    @Test
    void heapSortAndTopKAgreeWithJdkSorting() {
        Random random = new Random(9);
        for (int size = 0; size < 80; size++) {
            int[] values = random.ints(size, -20, 21).toArray();
            int[] expected = values.clone();
            Arrays.sort(expected);
            int k = size / 2;
            List<Integer> top = new java.util.ArrayList<>();
            for (int i = size - 1; i >= size - k; i--) {
                top.add(expected[i]);
            }
            assertEquals(top, TopKElements.largest(values, k));
            HeapSort.sort(values);
            assertArrayEquals(expected, values);
        }
    }
}
