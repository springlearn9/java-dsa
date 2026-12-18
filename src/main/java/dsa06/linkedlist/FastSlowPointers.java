package dsa06.linkedlist;

public class FastSlowPointers {
    public static ListNode middle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        System.out.println(middle(ListNode.of(1, 2, 3, 4)).value); // 3
    }
}
