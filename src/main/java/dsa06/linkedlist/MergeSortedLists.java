package dsa06.linkedlist;

public class MergeSortedLists {
    public static ListNode merge(ListNode first, ListNode second) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (first != null && second != null) {
            if (first.value <= second.value) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }
        tail.next = first == null ? second : first;
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode head = merge(ListNode.of(1, 3, 5), ListNode.of(2, 4));
        for (ListNode node = head; node != null; node = node.next) {
            System.out.println(node.value);
        }
    }
}
