package dsa16.ranges;

public class FenwickTree {
    private final long[] tree;

    public FenwickTree(int[] values) {
        tree = new long[values.length + 1];
        for (int i = 0; i < values.length; i++) {
            add(i, values[i]);
        }
    }

    public void add(int index, int delta) {
        java.util.Objects.checkIndex(index, tree.length - 1);
        for (int node = index + 1; node < tree.length; node += node & -node) {
            tree[node] += delta;
        }
    }

    public long prefixSum(int to) {
        java.util.Objects.checkFromToIndex(0, to, tree.length - 1);
        long result = 0;
        for (int node = to; node > 0; node -= node & -node) {
            result += tree[node];
        }
        return result;
    }

    public long sum(int from, int to) {
        java.util.Objects.checkFromToIndex(from, to, tree.length - 1);
        return prefixSum(to) - prefixSum(from);
    }

    public static void main(String[] args) {
        FenwickTree tree = new FenwickTree(new int[]{1, 2, 3, 4});
        tree.add(1, 5);
        System.out.println(tree.sum(1, 4)); // 14
    }
}
