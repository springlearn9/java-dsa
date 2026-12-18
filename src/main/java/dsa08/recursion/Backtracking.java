package dsa08.recursion;

import java.util.ArrayList;
import java.util.List;

public class Backtracking {
    public static List<List<Integer>> subsets(int[] values) {
        List<List<Integer>> result = new ArrayList<>();
        choose(values, 0, new ArrayList<>(), result);
        return result;
    }

    private static void choose(int[] values, int index, List<Integer> current,
                               List<List<Integer>> result) {
        if (index == values.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        choose(values, index + 1, current, result);
        current.add(values[index]);
        choose(values, index + 1, current, result);
        current.remove(current.size() - 1);
    }

    public static void main(String[] args) {
        System.out.println(subsets(new int[]{1, 2})); // [[], [2], [1], [1, 2]]
    }
}
