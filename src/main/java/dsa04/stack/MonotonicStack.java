package dsa04.stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MonotonicStack {
    public static int[] stockSpans(int[] prices) {
        int[] spans = new int[prices.length];
        Deque<Integer> decreasing = new ArrayDeque<>();
        for (int day = 0; day < prices.length; day++) {
            while (!decreasing.isEmpty() && prices[decreasing.peek()] <= prices[day]) {
                decreasing.pop();
            }
            spans[day] = decreasing.isEmpty() ? day + 1 : day - decreasing.peek();
            decreasing.push(day);
        }
        return spans;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(stockSpans(new int[]{100, 80, 60, 70, 60, 75, 85})));
    }
}
