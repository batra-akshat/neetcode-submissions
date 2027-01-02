class LRUCache {

    static class Node {
        int key;
        int val;
        Node next;
        Node prev;
        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    int capacity;
    Map<Integer, Node> cache;
    Node dummyHead;
    Node dummyTail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = HashMap.newHashMap(capacity);
        dummyHead = new Node(-1,-1);
        dummyTail = new Node(-1,-1);
        dummyHead.next = dummyTail;
        dummyTail.prev = dummyHead;
    }

    public int get(int key) {
        if(cache.containsKey(key)) {
            var node = cache.get(key);
            deleteNode(node);
            insertAtFront(node);
            return cache.get(key).val;
        }
        return -1;
    }

    public void put(int key, int value) {
        if(cache.containsKey(key)) {
            var node = cache.get(key);
            node.val = value;
            deleteNode(node);
            insertAtFront(node);
        } else {
            if(cache.size() < capacity) {
                var node = new Node(key, value);
                insertAtFront(node);
                cache.put(key,node);
            } else {
                var lru = dummyTail.prev;
                deleteNode(lru);
                cache.remove(lru.key);
                var node = new Node(key, value);
                insertAtFront(node);
                cache.put(key,node);
            }
        }
    }

    private void deleteNode(Node node) {
        var prev = node.prev;
        var next = node.next;
        prev.next = next;
        next.prev = prev;
        node.next = null;
        node.prev = null;
    }

    private void insertAtFront(Node node) {
        var next = dummyHead.next;
        dummyHead.next = node;
        node.prev = dummyHead;
        node.next = next;
        next.prev = node;
    }
}