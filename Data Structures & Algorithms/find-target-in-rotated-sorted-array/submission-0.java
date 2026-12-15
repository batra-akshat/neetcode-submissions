class Solution {

    public int search(int[] nums, int target) {
        int pivot = findPivot(nums);
        int ans1 = binarySearch(nums, 0, pivot-1, target);
        if(ans1 != -1) {
            return ans1;
        }
        return binarySearch(nums, pivot, nums.length-1, target);
    }

    private int findPivot(int[] nums) {
        int n = nums.length;
        int lo = 0, hi = n-1;
        if(nums.length == 1) {
            return nums[0];
        }
        while (lo < hi) {
            int mid = (lo +hi)/2;
            if (nums[mid] > nums[hi]){
                lo = mid+1;
            } else {
                hi = mid;
            }
        }
        return hi;
    }

    private int binarySearch(int[] a, int lo, int hi, int t) {
        while (lo<=hi) {
            int mid = (lo + hi)/2;
            if(a[mid] == t) {
                return mid;
            } else if (a[mid] > t) {
                hi = mid-1;
            } else {
                lo = mid + 1;
            }
        }
        return -1;
    }
}