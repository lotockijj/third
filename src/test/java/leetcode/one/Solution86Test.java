package leetcode.one;

import leetcode.asked.ListNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static leetcode.one.ListNodeUtils.assertListEquals;

class Solution86Test {

    private Solution86 unit;

    @BeforeEach
    void setUp() {
        unit = new Solution86();
    }

    @Test
    void partition1() {
        ListNode head = ListNode.getListOfNodes(2, 5, 2, 3, 4, 1);

        ListNode partition = unit.partition(head, 3);

        assertListEquals(new int[]{1, 2, 2, 4, 3, 5}, partition);
    }

    @Test
    void partition2() {
        ListNode head = ListNode.getListOfNodes(1, 2);

        ListNode partition = unit.partition(head, 2);

        assertListEquals(new int[]{1, 2}, partition);
    }

    @Test
    void partition3() {
        ListNode head = ListNode.getListOfNodes(1);

        ListNode partition = unit.partition(head, 0);

        assertListEquals(new int[]{1}, partition);
    }
}