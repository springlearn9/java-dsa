package dsa16.ranges;

public class SegmentTree {
    private final int size;
    private final long[] tree;

    public SegmentTree(int[] values) {
        size = values.length;
        tree = new long[Math.multiplyExact(2, size)];
        for (int i = 0; i < size; i++) {
            tree[size + i] = values[i];
        }
        for (int node = size - 1; node > 0; node--) {
            tree[node] = tree[node * 2] + tree[node * 2 + 1];
        }
    }

    public void set(int index, int value) {
        java.util.Objects.checkIndex(index, size);
        int node = size + index;
        tree[node] = value;
        while (node > 1) {
            node /= 2;
            tree[node] = tree[node * 2] + tree[node * 2 + 1];
        }
    }

    public long sum(int from, int to) {
        java.util.Objects.checkFromToIndex(from, to, size);
        long result = 0;
        int left = from + size;
        int right = to + size;
        while (left < right) {
            if ((left & 1) == 1) {
                result += tree[left++];
            }
            if ((right & 1) == 1) {
                result += tree[--right];
            }
            left /= 2;
            right /= 2;
        }
        return result;
    }

    public static void main(String[] args) {
        SegmentTree tree = new SegmentTree(new int[]{1, 3, 5});
        System.out.println(tree.sum(0, 3)); // 9
        tree.set(1, 2);
        System.out.println(tree.sum(0, 3)); // 8
    }
}
