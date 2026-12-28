/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
        int len = 0;
        ListNode cur = head;
        while (cur!=null) {
            len++;
            cur = cur.next;
        }
        int firstHalf = (len + 1)/2;
        int secondHalf = len - firstHalf;
        cur = head;
        len = 1;
        while (len != firstHalf) {
            cur = cur.next;
            len++;
        }
        var next = cur.next;
        cur.next =null;
        var curA = head;
        var curB = reverseList(next);
        while (curA != null && curB != null) {
            ListNode nextA = curA.next;
            ListNode nextB = curB.next;
            curA.next = curB;
            curB.next = nextA;
            curA = nextA;
            curB = nextB;
        }
    }

    private ListNode reverseList(ListNode head) {
        ListNode cur = head;
        ListNode prev = null;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }
}
