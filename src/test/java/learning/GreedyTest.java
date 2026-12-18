package learning;

import dsa13.greedy.ActivitySelection;
import dsa13.greedy.HuffmanCoding;
import dsa13.greedy.IntervalScheduling;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class GreedyTest {
    @Test
    void activitySelectionAllowsTouchingButNotOverlappingActivities() {
        ActivitySelection.Activity first = new ActivitySelection.Activity(1, 3);
        ActivitySelection.Activity second = new ActivitySelection.Activity(3, 4);
        assertEquals(List.of(first, second), ActivitySelection.select(
                List.of(new ActivitySelection.Activity(2, 5), second, first)));
        assertEquals(List.of(), ActivitySelection.select(List.of()));
        assertThrows(IllegalArgumentException.class, () -> new ActivitySelection.Activity(2, 2));
    }

    @Test
    void activityGreedyAgreesWithAllCompatibleSubsets() {
        Random random = new Random(13);
        for (int trial = 0; trial < 50; trial++) {
            List<ActivitySelection.Activity> activities = new ArrayList<>();
            for (int i = 0; i < 8; i++) {
                int start = random.nextInt(12) - 4;
                activities.add(new ActivitySelection.Activity(start, start + 1 + random.nextInt(5)));
            }
            int best = 0;
            for (int mask = 0; mask < (1 << activities.size()); mask++) {
                boolean compatible = true;
                for (int i = 0; i < activities.size(); i++) {
                    for (int j = i + 1; j < activities.size(); j++) {
                        if ((mask & (1 << i)) != 0 && (mask & (1 << j)) != 0) {
                            ActivitySelection.Activity a = activities.get(i);
                            ActivitySelection.Activity b = activities.get(j);
                            if (a.start() < b.finish() && b.start() < a.finish()) {
                                compatible = false;
                            }
                        }
                    }
                }
                if (compatible) {
                    best = Math.max(best, Integer.bitCount(mask));
                }
            }
            assertEquals(best, ActivitySelection.select(activities).size());
        }
    }

    @Test
    void schedulingReleasesRoomsAtEndTimes() {
        assertEquals(2, IntervalScheduling.minimumRooms(List.of(
                new IntervalScheduling.Meeting(0, 30), new IntervalScheduling.Meeting(5, 10),
                new IntervalScheduling.Meeting(15, 20))));
        assertEquals(1, IntervalScheduling.minimumRooms(List.of(
                new IntervalScheduling.Meeting(-2, 0), new IntervalScheduling.Meeting(0, 2))));
        assertEquals(0, IntervalScheduling.minimumRooms(List.of()));
        assertThrows(IllegalArgumentException.class, () -> new IntervalScheduling.Meeting(1, 0));
    }

    @Test
    void huffmanCodesArePrefixFreeAndHaveOptimalExampleCost() {
        Map<Character, Integer> frequencies = Map.of('a', 5, 'b', 9, 'c', 12, 'd', 13, 'e', 16, 'f', 45);
        Map<Character, String> codes = HuffmanCoding.codes(frequencies);
        assertEquals(frequencies.keySet(), codes.keySet());
        int cost = 0;
        for (Map.Entry<Character, String> code : codes.entrySet()) {
            cost += frequencies.get(code.getKey()) * code.getValue().length();
            for (Map.Entry<Character, String> other : codes.entrySet()) {
                if (!code.getKey().equals(other.getKey())) {
                    assertFalse(other.getValue().startsWith(code.getValue()));
                }
            }
        }
        assertEquals(224, cost);
        assertEquals("0", codes.get('f'));
        assertEquals(Map.of('x', "0"), HuffmanCoding.codes(Map.of('x', 1)));
        assertEquals(Map.of(), HuffmanCoding.codes(Map.of()));
        assertEquals(Map.of('a', "0", 'b', "1"), HuffmanCoding.codes(Map.of('b', 1, 'a', 1)));
        assertThrows(IllegalArgumentException.class, () -> HuffmanCoding.codes(Map.of('a', 0)));
    }
}
