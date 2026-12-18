package dsa06.linkedlist;

public class ListNode {
    public final int value;
    public ListNode next;

    public ListNode(int value) {
        this.value = value;
    }

    public static ListNode of(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }
}
