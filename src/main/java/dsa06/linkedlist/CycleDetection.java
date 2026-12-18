package dsa06.linkedlist;

public class CycleDetection {
    public static ListNode cycleEntry(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode entry = head;
                while (entry != slow) {
                    entry = entry.next;
                    slow = slow.next;
                }
                return entry;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        ListNode head = ListNode.of(1, 2, 3);
        head.next.next.next = head.next;
        System.out.println(cycleEntry(head).value); // 2
    }
}
