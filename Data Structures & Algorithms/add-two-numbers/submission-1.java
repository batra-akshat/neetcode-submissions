class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        var dummy = new ListNode(0);
        var ans = dummy;
        var cur1 = l1;
        var cur2 = l2;
        int sum = 0, carry = 0;
        while (cur1!=null && cur2!=null) {
            sum = (cur1.val + cur2.val + carry)%10;
            carry = (cur1.val + cur2.val + carry)/10;
            dummy.next = new ListNode(sum);
            dummy = dummy.next;
            cur1 = cur1.next;
            cur2 = cur2.next;
        }
        while (cur1!=null) {
            sum = (cur1.val + carry)%10;
            carry = (cur1.val + carry)/10;
            dummy.next = new ListNode(sum);
            dummy = dummy.next;
            cur1 = cur1.next;
        }
        while (cur2!=null) {
            sum = (cur2.val + carry)%10;
            carry = (cur2.val + carry)/10;
            dummy.next = new ListNode(sum);
            dummy = dummy.next;
            cur2 = cur2.next;
        }
        if(carry > 0) {
            dummy.next = new ListNode(carry);
        }
        return ans.next;
    }
}
