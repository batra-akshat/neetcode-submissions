class Solution {
    public int maxProfit(int[] p) {
        int ans = 0;
        int n =p.length;
        int suf = p[n-1];
        for(int i=n-2;i>=0;i--) {
            ans = Math.max(ans, suf - p[i]);
            suf = Math.max(suf, p[i]);
        }
        return ans;
    }
}


