class Solution {
    public int maxArea(int[] heights) {
        int l = 0, r = heights.length-1;
        int ans = 0;
        while (l<r) {
            int minHeight = Math.min(heights[l], heights[r]);
            ans = Math.max(ans, minHeight*(r-l));
            if(minHeight == heights[l]) l++;
            else r--;
        }
        return ans;
    }
}
