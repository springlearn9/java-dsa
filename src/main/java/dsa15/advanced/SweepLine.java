package dsa15.advanced;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SweepLine {
    public record Interval(int start, int end) {
        public Interval {
            if (start >= end) {
                throw new IllegalArgumentException("Interval start must precede end");
            }
        }
    }

    public static int maximumOverlap(List<Interval> intervals) {
        Map<Integer, Integer> events = new TreeMap<>();
        for (Interval interval : intervals) {
            events.merge(interval.start(), 1, Integer::sum);
            events.merge(interval.end(), -1, Integer::sum);
        }
        int active = 0;
        int best = 0;
        for (int delta : events.values()) {
            active += delta;
            best = Math.max(best, active);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maximumOverlap(List.of(new Interval(1, 4), new Interval(2, 5),
                new Interval(4, 6)))); // 2
    }
}
