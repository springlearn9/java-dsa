package dsa05.queues;

import java.util.NoSuchElementException;

public class CircularQueue {
    private final int[] values;
    private int head;
    private int size;

    public CircularQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        values = new int[capacity];
    }

    public void enqueue(int value) {
        if (size == values.length) {
            throw new IllegalStateException("Queue is full");
        }
        values[(head + size) % values.length] = value;
        size++;
    }

    public int dequeue() {
        int value = peek();
        head = (head + 1) % values.length;
        size--;
        return value;
    }

    public int peek() {
        if (size == 0) {
            throw new NoSuchElementException("Queue is empty");
        }
        return values[head];
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue(2);
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println(queue.dequeue()); // 10
        queue.enqueue(30);
        System.out.println(queue.dequeue()); // 20
        System.out.println(queue.dequeue()); // 30
    }
}
