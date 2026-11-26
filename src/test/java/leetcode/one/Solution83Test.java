package leetcode.one;

import leetcode.asked.ListNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static leetcode.one.ListNodeUtils.assertListEquals;

class Solution83Test {

    private  Solution83 unit;

    @BeforeEach
    void setUp() {
        unit = new Solution83();
    }

    @Test
    void deleteDuplicates1() {
        ListNode head = ListNode.getListOfNodes(2, 1, 1);

        assertListEquals(new int[]{1, 2}, unit.deleteDuplicates(head));
    }

    @Test
    void deleteDuplicates2() {
        ListNode head = ListNode.getListOfNodes(3, 3, 2, 1, 1);

        assertListEquals(new int[]{1, 2, 3}, unit.deleteDuplicates(head));
    }

}