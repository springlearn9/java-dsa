package dsa09.heap;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public record Task(String name, int priority) {}

    public static List<Task> schedule(List<Task> tasks) {
        PriorityQueue<Task> pending = new PriorityQueue<>(
                Comparator.comparingInt(Task::priority).thenComparing(Task::name));
        pending.addAll(tasks);
        List<Task> ordered = new ArrayList<>();
        while (!pending.isEmpty()) {
            ordered.add(pending.remove());
        }
        return ordered;
    }

    public static void main(String[] args) {
        System.out.println(schedule(List.of(new Task("Study", 2), new Task("Fix build", 1))));
    }
}
