package dsa06.linkedlist;

public class ReverseList {
    public static ListNode reverse(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode following = current.next;
            current.next = previous;
            previous = current;
            current = following;
        }
        return previous;
    }

    public static void main(String[] args) {
        for (ListNode node = reverse(ListNode.of(1, 2, 3)); node != null; node = node.next) {
            System.out.println(node.value); // 3, 2, 1
        }
    }
}
