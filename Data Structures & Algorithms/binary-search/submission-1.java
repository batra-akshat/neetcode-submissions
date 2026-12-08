class Solution {
    public int search(int[] a, int t) {
        int n = a.length;
        int l = 0, r = n-1;
        while (l<=r) {
            int mid = (l+r)>>1;
            if(a[mid] > t) {
                r = mid-1;
            } else if (a[mid] < t) {
                l = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}