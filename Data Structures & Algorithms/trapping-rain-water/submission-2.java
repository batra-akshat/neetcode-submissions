class Solution {
    public int trap(int[] h) {
        int n = h.length;
        int[] suf = new int[n];
        int[] pre = new int[n];
        pre[0] = h[0];
        suf[n-1] = h[n-1];
        for(int i=1;i<n;i++) {
            pre[i] = Math.max(h[i], pre[i-1]);
            suf[n-1-i] = Math.max(suf[n-i], h[n-1-i]);
        }
        int ans = 0;
        for(int i=1;i<n-1;i++) {
           int waterTrapped = Math.min(suf[i+1], pre[i-1]) - h[i];
           if(waterTrapped > 0) {
               ans += waterTrapped;
           }
        }
        return ans;
    }
}