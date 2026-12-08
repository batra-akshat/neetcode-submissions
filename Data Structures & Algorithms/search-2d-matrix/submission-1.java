
class Solution {
    public boolean searchMatrix(int[][] a, int t) {
        int m = a[0].length;
        int lowerBoundRow = lowerBoundRow(a, t);
        if (lowerBoundRow == -1) {
            return false;
        }
        int l = 0, r = m-1;
        while (l <= r) {
            int mid = (l+r)/2;
            if(a[lowerBoundRow][mid] == t) {
                return true;
            } else if (a[lowerBoundRow][mid] < t) {
                l = mid+1;
            } else {
                r = mid-1;
            }
        }
        return false;
    }

    private int lowerBoundRow(int[][] a, int target) {
        int l = 0, r = a.length; // Allow "no row starts above target."

        while (l < r) {
            int mid = (r + l) / 2;
            if (a[mid][0] <= target) {
                l = mid + 1;
            } else {
                r = mid; // This could be the first row above target.
            }
        }

        return l - 1;
    }
}
