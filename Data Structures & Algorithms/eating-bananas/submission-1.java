class Solution {
    public int minEatingSpeed(int[] a, int h) {
        int lo = 1, hi = Integer.MAX_VALUE;
        int ans = -1;
        while (lo<=hi) {
            int mid = lo + (hi-lo)/2;
            if(canEatBananasAtMid(a,h,mid)) {
                ans = mid;
                hi = mid-1;
            } else {
                lo=mid+1;
            }
        }
        return ans;
    }

    private boolean canEatBananasAtMid(int[] a, int h, int mid) {
        int hours = 0;
        for(int num : a){
            hours += (num/mid);
            if(num%mid!=0){
                hours++;
            }
        }
        return hours<=h;
    }
}

