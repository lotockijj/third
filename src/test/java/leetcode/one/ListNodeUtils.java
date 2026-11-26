package leetcode.one;

import leetcode.asked.ListNode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ListNodeUtils {

    public static void assertListEquals(int[] expected, ListNode actual) {
        int index = 0;

        while (actual != null) {
            assertTrue(index < expected.length, "Returned list contains too many elements");
            assertEquals(expected[index], actual.val);
            actual = actual.next;
            index++;
        }
        assertEquals(expected.length, index, "Returned list contains too few elements");
    }
}
