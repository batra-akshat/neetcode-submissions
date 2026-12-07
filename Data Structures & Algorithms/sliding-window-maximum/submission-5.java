class Solution {
    public int[] maxSlidingWindow(int[] a, int k) {
        int n = a.length;
        Deque<Integer> dq = new ArrayDeque<>(k);
        for(int i = 0; i<k;i++) {
            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) {
                dq.pollLast();
            }
            dq.addLast(i);
        }
        int[] ans = new int[n-k+1];
        ans[0] = a[dq.peekFirst()];
        int l = 1, r = k;
        while (r < n) {
            while (!dq.isEmpty() && a[dq.peekLast()] <= a[r]) {
                dq.pollLast();
            }
            while (!dq.isEmpty() && dq.peekFirst() <= r - k) {
                dq.pollFirst();
            }
            dq.addLast(r);
            ans[l] = a[dq.peekFirst()];
            r++;
            l++;
        }
        return ans;
    }
}