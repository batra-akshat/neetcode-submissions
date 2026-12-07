class Solution {
    public int[] maxSlidingWindow(int[] a, int k) {
    int[] ans = new int[a.length - k + 1];
    Deque<Integer> dq = new ArrayDeque<>(k);

    for (int r = 0; r < a.length; r++) {
        if (!dq.isEmpty() && dq.peekFirst() <= r - k) {
            dq.pollFirst();
        }

        while (!dq.isEmpty() && a[dq.peekLast()] <= a[r]) {
            dq.pollLast();
        }
        dq.addLast(r);

        if (r >= k - 1) {
            ans[r - k + 1] = a[dq.peekFirst()];
        }
    }

    return ans;
}
}