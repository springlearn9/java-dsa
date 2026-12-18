package dsa04.stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class MinStack {
    private record Entry(int value, int minimum) {}

    private final Deque<Entry> entries = new ArrayDeque<>();

    public void push(int value) {
        entries.push(new Entry(value, entries.isEmpty() ? value : Math.min(value, min())));
    }

    public int pop() {
        requireEntry();
        return entries.pop().value();
    }

    public int peek() {
        requireEntry();
        return entries.peek().value();
    }

    public int min() {
        requireEntry();
        return entries.peek().minimum();
    }

    private void requireEntry() {
        if (entries.isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
    }

    public static void main(String[] args) {
        MinStack stack = new MinStack();
        stack.push(3);
        stack.push(1);
        stack.push(2);
        System.out.println(stack.min()); // 1
    }
}
