/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node,Node> originalToCopy = new HashMap<>();
        Node cur = head;
        while (cur!=null) {
            Node copy = new Node(cur.val);
            originalToCopy.put(cur, copy);
            cur = cur.next;
        }
        cur = head;
        while (cur!=null) {
            var copy = originalToCopy.get(cur);
            copy.next = originalToCopy.getOrDefault(cur.next, null);
            copy.random = originalToCopy.getOrDefault(cur.random, null);
            cur = cur.next;
        }
        return originalToCopy.getOrDefault(head, null);
    }
}
