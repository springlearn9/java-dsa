package dsa13.greedy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ActivitySelection {
    public record Activity(int start, int finish) {
        public Activity {
            if (start >= finish) {
                throw new IllegalArgumentException("Activity start must precede finish");
            }
        }
    }

    public static List<Activity> select(List<Activity> activities) {
        List<Activity> sorted = new ArrayList<>(activities);
        sorted.sort(Comparator.comparingInt(Activity::finish).thenComparingInt(Activity::start));
        List<Activity> selected = new ArrayList<>();
        long availableAt = Long.MIN_VALUE;
        for (Activity activity : sorted) {
            if (activity.start() >= availableAt) {
                selected.add(activity);
                availableAt = activity.finish();
            }
        }
        return selected;
    }

    public static void main(String[] args) {
        System.out.println(select(List.of(new Activity(1, 3), new Activity(2, 5), new Activity(3, 4))));
    }
}
