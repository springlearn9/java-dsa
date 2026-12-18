package learning;

import dsa14.bits.BasicOperations;
import dsa14.bits.CountingSetBits;
import dsa14.bits.XorTricks;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class BitsTest {
    @Test
    void basicOperationsHandleTheSignBitAndRejectWrappedIndices() {
        assertEquals(10, BasicOperations.set(8, 1));
        assertEquals(2, BasicOperations.clear(10, 3));
        assertEquals(8, BasicOperations.toggle(10, 1));
        assertTrue(BasicOperations.isSet(10, 3));
        assertFalse(BasicOperations.isSet(10, 0));
        assertEquals(Integer.MIN_VALUE, BasicOperations.set(0, 31));
        assertEquals(0, BasicOperations.clear(Integer.MIN_VALUE, 31));
        assertThrows(IllegalArgumentException.class, () -> BasicOperations.set(0, 32));
        assertThrows(IllegalArgumentException.class, () -> BasicOperations.toggle(0, -1));
    }

    @Test
    void bitCountSupportsAllSignedInts() {
        assertEquals(3, CountingSetBits.count(13));
        assertEquals(0, CountingSetBits.count(0));
        assertEquals(32, CountingSetBits.count(-1));
        assertEquals(1, CountingSetBits.count(Integer.MIN_VALUE));
        Random random = new Random(14);
        for (int i = 0; i < 500; i++) {
            int value = random.nextInt();
            assertEquals(Integer.bitCount(value), CountingSetBits.count(value));
        }
    }

    @Test
    void xorCancelsPairsIncludingNegativeValues() {
        assertEquals(4, XorTricks.singleNumber(new int[]{4, 1, 2, 1, 2}));
        assertEquals(0, XorTricks.singleNumber(new int[]{-1, 0, -1}));
        assertEquals(Integer.MIN_VALUE, XorTricks.singleNumber(new int[]{Integer.MIN_VALUE}));
        assertThrows(IllegalArgumentException.class, () -> XorTricks.singleNumber(new int[0]));
    }
}
