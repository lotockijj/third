package leetcode.one;

import leetcode.asked.ListNode;

public class Solution86 {

    public ListNode partition(ListNode head, int x) {
        ListNode current = head;
        ListNode lower = null;
        ListNode lowerStart = null;
        ListNode higher = null;
        ListNode higherStart = null;
        while (current != null) {
            if (current.val >= x) {
                if (higher == null) {
                    higher = current;
                    higherStart = current;
                } else {
                    higher.next = current;
                    higher = higher.next;
                }
            } else {
                if (lower == null) {
                    lower = current;
                    lowerStart = current;
                } else {
                    lower.next = current;
                    lower = lower.next;
                }
            }
            current = current.next;
        }
        if (lower != null && higher != null) {
            lower.next = higherStart;
            higher.next = null;
        } else if (higher != null) {
            return higherStart;
        }
        return lowerStart;
    }
}
