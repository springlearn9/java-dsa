package dsa13.greedy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class IntervalScheduling {
    public record Meeting(int start, int end) {
        public Meeting {
            if (start >= end) {
                throw new IllegalArgumentException("Meeting start must precede end");
            }
        }
    }

    public static int minimumRooms(List<Meeting> meetings) {
        List<Meeting> sorted = new ArrayList<>(meetings);
        sorted.sort(Comparator.comparingInt(Meeting::start));
        PriorityQueue<Integer> endingTimes = new PriorityQueue<>();
        int rooms = 0;
        for (Meeting meeting : sorted) {
            while (!endingTimes.isEmpty() && endingTimes.peek() <= meeting.start()) {
                endingTimes.remove();
            }
            endingTimes.add(meeting.end());
            rooms = Math.max(rooms, endingTimes.size());
        }
        return rooms;
    }

    public static void main(String[] args) {
        System.out.println(minimumRooms(List.of(new Meeting(0, 30), new Meeting(5, 10),
                new Meeting(15, 20)))); // 2
    }
}
