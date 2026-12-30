class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int len = 0;
        ListNode cur = head;
        while (cur!=null) {
            len++;
            cur = cur.next;
        }
        var idxToRemove = len - n; // zero idx based
        cur = head;
        len=0;
        ListNode prev = null;
        if(idxToRemove == 0) {
            return head.next;
        }
        while (cur!=null) {
            if(idxToRemove == len) {
                prev.next = cur.next;
                cur.next = null;
                break;
            }
            prev = cur;
            len++;
            cur = cur.next;
        }
        return head;
    }
}