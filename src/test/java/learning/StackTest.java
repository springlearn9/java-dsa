package learning;

import dsa04.stack.BalancedParentheses;
import dsa04.stack.MinStack;
import dsa04.stack.MonotonicStack;
import dsa04.stack.NextGreaterSmaller;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {
    @Test
    void stockSpansIncludeEqualPrices() {
        assertArrayEquals(new int[]{1, 1, 1, 2, 1, 4, 6},
                MonotonicStack.stockSpans(new int[]{100, 80, 60, 70, 60, 75, 85}));
        assertArrayEquals(new int[]{1, 2, 3}, MonotonicStack.stockSpans(new int[]{4, 4, 4}));
        assertArrayEquals(new int[0], MonotonicStack.stockSpans(new int[0]));
    }

    @Test
    void bracketOrderMatters() {
        assertTrue(BalancedParentheses.isBalanced("{[()]}"));
        assertTrue(BalancedParentheses.isBalanced(""));
        assertFalse(BalancedParentheses.isBalanced("([)]"));
        assertFalse(BalancedParentheses.isBalanced(")"));
        assertFalse(BalancedParentheses.isBalanced("("));
        assertThrows(IllegalArgumentException.class, () -> BalancedParentheses.isBalanced("a"));
    }

    @Test
    void nextGreaterAndSmallerReturnStrictNeighborIndices() {
        int[] values = {4, 5, 2, 10};
        assertArrayEquals(new int[]{1, 3, 3, -1}, NextGreaterSmaller.nextGreaterIndices(values));
        assertArrayEquals(new int[]{2, 2, -1, -1}, NextGreaterSmaller.nextSmallerIndices(values));
        assertArrayEquals(new int[]{-1, -1}, NextGreaterSmaller.nextGreaterIndices(new int[]{2, 2}));
        assertArrayEquals(new int[]{-1, -1}, NextGreaterSmaller.nextSmallerIndices(new int[]{2, 2}));
        assertArrayEquals(new int[0], NextGreaterSmaller.nextGreaterIndices(new int[0]));
    }

    @Test
    void minimumSurvivesDuplicateMinimaAndEmptyAccessThrows() {
        MinStack stack = new MinStack();
        assertThrows(NoSuchElementException.class, stack::min);
        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
        stack.push(3);
        stack.push(1);
        stack.push(1);
        assertEquals(1, stack.min());
        assertEquals(1, stack.pop());
        assertEquals(1, stack.min());
        assertEquals(1, stack.pop());
        assertEquals(3, stack.peek());
        assertEquals(3, stack.min());
        stack.push(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, stack.min());
    }
}
