package learning;

import dsa06.linkedlist.CycleDetection;
import dsa06.linkedlist.FastSlowPointers;
import dsa06.linkedlist.ListNode;
import dsa06.linkedlist.MergeSortedLists;
import dsa06.linkedlist.ReverseList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {
    @Test
    void middleUsesSecondMiddleForEvenLengths() {
        assertNull(FastSlowPointers.middle(null));
        ListNode even = ListNode.of(1, 2, 3, 4);
        assertSame(even.next.next, FastSlowPointers.middle(even));
        assertEquals(2, FastSlowPointers.middle(ListNode.of(1, 2, 3)).value);
        ListNode single = ListNode.of(9);
        assertSame(single, FastSlowPointers.middle(single));
    }

    @Test
    void cycleDetectionUsesIdentityAndFindsEntry() {
        assertNull(CycleDetection.cycleEntry(null));
        assertNull(CycleDetection.cycleEntry(ListNode.of(1, 1, 1)));
        ListNode head = ListNode.of(1, 2, 3, 4);
        head.next.next.next.next = head.next;
        assertSame(head.next, CycleDetection.cycleEntry(head));
        ListNode self = ListNode.of(7);
        self.next = self;
        assertSame(self, CycleDetection.cycleEntry(self));
        ListNode atHead = ListNode.of(1, 2);
        atHead.next.next = atHead;
        assertSame(atHead, CycleDetection.cycleEntry(atHead));
    }

    @Test
    void reversalReusesNodesAndTerminatesTheOldHead() {
        assertNull(ReverseList.reverse(null));
        ListNode first = ListNode.of(1, 2, 3);
        ListNode second = first.next;
        ListNode third = second.next;
        assertSame(third, ReverseList.reverse(first));
        assertSame(second, third.next);
        assertSame(first, second.next);
        assertNull(first.next);
    }

    @Test
    void mergingIsSortedStableAndHandlesEmptyInputs() {
        assertNull(MergeSortedLists.merge(null, null));
        ListNode first = ListNode.of(1, 3, 5);
        ListNode second = ListNode.of(1, 2, 4);
        ListNode merged = MergeSortedLists.merge(first, second);
        assertSame(first, merged);
        assertSame(second, merged.next);
        for (int expected : new int[]{1, 1, 2, 3, 4, 5}) {
            assertNotNull(merged);
            assertEquals(expected, merged.value);
            merged = merged.next;
        }
        assertNull(merged);
        ListNode single = ListNode.of(8);
        assertSame(single, MergeSortedLists.merge(null, single));
    }
}
